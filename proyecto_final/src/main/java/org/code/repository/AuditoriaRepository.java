package org.code.repository;

import org.code.model.Auditoria;
import org.code.model.enums.TipoOperacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditoriaRepository extends JpaRepository<Auditoria, Long> {
    List<Auditoria> findAllByOrderByFechaHoraDesc();

    List<Auditoria> findByUsuarioIgnoreCaseOrderByFechaHoraDesc(String usuario);

    List<Auditoria> findByTipoOperacionOrderByFechaHoraDesc(TipoOperacion tipoOperacion);

    List<Auditoria> findByUsuarioIgnoreCaseAndTipoOperacionOrderByFechaHoraDesc(
            String usuario, TipoOperacion tipoOperacion);
}