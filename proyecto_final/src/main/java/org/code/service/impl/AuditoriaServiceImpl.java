package org.code.service.impl;

import lombok.RequiredArgsConstructor;
import org.code.dto.response.AuditoriaResponseDto;
import org.code.model.Auditoria;
import org.code.model.enums.TipoOperacion;
import org.code.repository.AuditoriaRepository;
import org.code.service.AuditoriaService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AuditoriaServiceImpl implements AuditoriaService {

    private final AuditoriaRepository auditoriaRepository;

    @Override
    public List<AuditoriaResponseDto> listar(String usuario, TipoOperacion tipo) {
        boolean hayUsuario = usuario != null && !usuario.isBlank();
        String u = hayUsuario ? usuario.trim() : null;

        List<Auditoria> resultado;
        if (hayUsuario && tipo != null) {
            resultado = auditoriaRepository.findByUsuarioIgnoreCaseAndTipoOperacionOrderByFechaHoraDesc(u, tipo);
        } else if (hayUsuario) {
            resultado = auditoriaRepository.findByUsuarioIgnoreCaseOrderByFechaHoraDesc(u);
        } else if (tipo != null) {
            resultado = auditoriaRepository.findByTipoOperacionOrderByFechaHoraDesc(tipo);
        } else {
            resultado = auditoriaRepository.findAllByOrderByFechaHoraDesc();
        }

        return resultado.stream().map(this::toResponse).toList();
    }

    private AuditoriaResponseDto toResponse(Auditoria a) {
        return new AuditoriaResponseDto(a.getId(), a.getTipoOperacion(), a.getFechaHora(),
                a.getUsuario(), a.getEntidad(), a.getEntidadId(),
                a.getValoresAnteriores(), a.getValoresNuevos());
    }
}