package org.code.audit;

import jakarta.persistence.EntityManager;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.code.model.Auditoria;
import org.code.model.enums.TipoOperacion;
import org.code.repository.AuditoriaRepository;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;
import tools.jackson.databind.json.JsonMapper;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@Aspect
@Component
public class AuditoriaAspect {

    private final AuditoriaRepository auditoriaRepository;
    private final JsonMapper jsonMapper;
    private final EntityManager entityManager;
    private final TransactionTemplate transactionTemplate;

    public AuditoriaAspect(AuditoriaRepository auditoriaRepository,
                           JsonMapper jsonMapper,
                           EntityManager entityManager,
                           PlatformTransactionManager transactionManager) {
        this.auditoriaRepository = auditoriaRepository;
        this.jsonMapper = jsonMapper;
        this.entityManager = entityManager;
        this.transactionTemplate = new TransactionTemplate(transactionManager);
    }

    // La transacción abarca el método del service Y el registro de auditoría:
    // si algo falla, se revierte todo (cambio y auditoría).
    @Around("@annotation(auditable)")
    public Object auditar(ProceedingJoinPoint pjp, Auditable auditable) {
        return transactionTemplate.execute(status -> {
            try {
                return ejecutarYRegistrar(pjp, auditable);
            } catch (RuntimeException | Error e) {
                throw e;
            } catch (Throwable t) {
                throw new IllegalStateException(t);
            }
        });
    }

    private Object ejecutarYRegistrar(ProceedingJoinPoint pjp, Auditable auditable) throws Throwable {
        TipoOperacion operacion = auditable.operacion();
        Long entidadId = operacion == TipoOperacion.INSERT ? null : primerArgumentoId(pjp);

        String anteriores = null;
        if (operacion != TipoOperacion.INSERT && entidadId != null) {
            anteriores = instantanea(auditable.entidad(), entidadId);
        }

        Object resultado = pjp.proceed();

        String nuevos = null;
        if (operacion != TipoOperacion.DELETE && resultado != null) {
            Map<String, Object> mapa = aMapa(resultado);
            nuevos = jsonMapper.writeValueAsString(mapa);
            if (mapa.get("id") instanceof Number n) {
                entidadId = n.longValue();
            }
        }

        Auditoria auditoria = new Auditoria();
        auditoria.setTipoOperacion(operacion);
        auditoria.setFechaHora(LocalDateTime.now());
        auditoria.setUsuario(usuarioActual());
        auditoria.setEntidad(auditable.entidad().getSimpleName());
        auditoria.setEntidadId(entidadId);
        auditoria.setValoresAnteriores(anteriores);
        auditoria.setValoresNuevos(nuevos);
        auditoriaRepository.save(auditoria);

        return resultado;
    }

    private Long primerArgumentoId(ProceedingJoinPoint pjp) {
        Object[] args = pjp.getArgs();
        return (args.length > 0 && args[0] instanceof Long id) ? id : null;
    }

    private String instantanea(Class<?> clase, Long id) {
        Object entidad = entityManager.find(clase, id);
        if (entidad == null) {
            return null;
        }
        Map<String, Object> mapa = aMapa(entidad);
        mapa.remove("password");
        return jsonMapper.writeValueAsString(mapa);
    }

    @SuppressWarnings("unchecked")
    private Map<String, Object> aMapa(Object objeto) {
        return new LinkedHashMap<>(jsonMapper.convertValue(objeto, Map.class));
    }

    private String usuarioActual() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) {
            return "sistema";
        }
        if (auth instanceof AnonymousAuthenticationToken) {
            return "anonimo";
        }
        return auth.getName();
    }
}