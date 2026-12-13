package org.code.repository;

import org.code.model.DetalleMovimiento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DetalleMovimientoRepository extends JpaRepository<DetalleMovimiento, Long> {
    boolean existsByProductoId(Long productoId);
}
