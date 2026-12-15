package org.code.repository;

import org.code.model.InventarioBodega;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InventarioBodegaRepository extends JpaRepository<InventarioBodega, Long> {
    boolean existsByBodegaId(Long bodegaId);
    boolean existsByProductoId(Long productoId);

    Optional<InventarioBodega> findByBodegaIdAndProductoId(Long bodegaId, Long productoId);

    @Query("select coalesce(sum(i.cantidad), 0) from InventarioBodega i where i.bodega.id = :bodegaId")
    Long totalUnidadesPorBodega(@Param("bodegaId") Long bodegaId);

    @Query("select coalesce(sum(i.cantidad), 0) from InventarioBodega i where i.producto.id = :productoId")
    Long totalUnidadesPorProducto(@Param("productoId") Long productoId);

    @Query("select coalesce(sum(i.cantidad), 0L) from InventarioBodega i")
    Long totalUnidades();
}