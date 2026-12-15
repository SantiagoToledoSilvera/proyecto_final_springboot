package org.code.mapper;

import org.code.dto.response.MovimientoResponseDto;
import org.code.model.Bodega;
import org.code.model.DetalleMovimiento;
import org.code.model.Movimiento;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MovimientoMapper {

    public MovimientoResponseDto toResponse(Movimiento movimiento, List<DetalleMovimiento> detalles) {
        return new MovimientoResponseDto(
                movimiento.getId(),
                movimiento.getFecha(),
                movimiento.getTipo(),
                movimiento.getUsuario().getUsername(),
                resumen(movimiento.getBodegaOrigen()),
                resumen(movimiento.getBodegaDestino()),
                detalles.stream()
                        .map(d -> new MovimientoResponseDto.Item(
                                d.getProducto().getId(),
                                d.getProducto().getNombre(),
                                d.getCantidad()))
                        .toList()
        );
    }

    private MovimientoResponseDto.BodegaResumen resumen(Bodega bodega) {
        return bodega == null ? null : new MovimientoResponseDto.BodegaResumen(bodega.getId(), bodega.getNombre());
    }
}