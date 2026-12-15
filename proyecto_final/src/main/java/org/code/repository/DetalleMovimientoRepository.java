package org.code.repository;

import org.code.model.DetalleMovimiento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface DetalleMovimientoRepository extends JpaRepository<DetalleMovimiento, Long> {
    boolean existsByProductoId(Long productoId);

    List<DetalleMovimiento> findByMovimientoId(Long movimientoId);

    List<DetalleMovimiento> findByMovimientoIdIn(Collection<Long> movimientoIds);
}
