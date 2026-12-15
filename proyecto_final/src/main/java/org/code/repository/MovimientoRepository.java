package org.code.repository;

import org.code.model.Movimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface MovimientoRepository extends JpaRepository<Movimiento, Long> {
    boolean existsByBodegaOrigenIdOrBodegaDestinoId(Long origenId, Long destinoId);

    List<Movimiento> findAllByOrderByFechaDesc();

    List<Movimiento> findByFechaBetweenOrderByFechaDesc(LocalDateTime inicio, LocalDateTime fin);
}