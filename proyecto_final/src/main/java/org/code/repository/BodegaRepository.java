package org.code.repository;

import org.code.dto.response.StockBodegaDto;
import org.code.model.Bodega;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BodegaRepository extends JpaRepository<Bodega, Long> {

    @Query("select new org.code.dto.response.StockBodegaDto(b.id, b.nombre, b.capacidad, coalesce(sum(i.cantidad), 0L)) "
            + "from Bodega b left join InventarioBodega i on i.bodega = b "
            + "group by b.id, b.nombre, b.capacidad order by b.nombre")
    List<StockBodegaDto> stockPorBodega();
}