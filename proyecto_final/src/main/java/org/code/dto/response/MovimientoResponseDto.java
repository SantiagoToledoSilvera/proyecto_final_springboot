package org.code.dto.response;

import org.code.model.enums.TipoMovimiento;

import java.time.LocalDateTime;
import java.util.List;

public record MovimientoResponseDto(
        Long id,
        LocalDateTime fecha,
        TipoMovimiento tipo,
        String usuario,
        BodegaResumen bodegaOrigen,
        BodegaResumen bodegaDestino,
        List<Item> items
) {
    public record BodegaResumen(Long id, String nombre) {}

    public record Item(Long productoId, String productoNombre, Integer cantidad) {}
}