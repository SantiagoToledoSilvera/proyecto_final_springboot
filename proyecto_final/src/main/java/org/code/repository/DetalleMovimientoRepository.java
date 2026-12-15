package org.code.repository;

import org.code.dto.response.ProductoMovidoDto;
import org.code.model.DetalleMovimiento;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Collection;
import java.util.List;

public interface DetalleMovimientoRepository extends JpaRepository<DetalleMovimiento, Long> {
    boolean existsByProductoId(Long productoId);

    List<DetalleMovimiento> findByMovimientoId(Long movimientoId);

    List<DetalleMovimiento> findByMovimientoIdIn(Collection<Long> movimientoIds);

    @Query("select new org.code.dto.response.ProductoMovidoDto(p.id, p.nombre, sum(d.cantidad), count(d)) "
            + "from DetalleMovimiento d join d.producto p "
            + "group by p.id, p.nombre order by sum(d.cantidad) desc, p.nombre asc")
    List<ProductoMovidoDto> productosMasMovidos(Pageable pageable);
}