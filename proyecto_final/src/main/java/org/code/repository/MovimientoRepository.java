package org.code.repository;

import org.code.model.Movimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MovimientoRepository extends JpaRepository<Movimiento, Long> {
    boolean existsByBodegaOrigenIdOrBodegaDestinoId(Long origenId, Long destinoId);
}
