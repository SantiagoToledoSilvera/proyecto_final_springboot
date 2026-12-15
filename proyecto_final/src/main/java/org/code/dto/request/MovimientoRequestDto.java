package org.code.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.code.model.enums.TipoMovimiento;

import java.util.List;

public record MovimientoRequestDto(
        @Schema(description = "Tipo de movimiento. Valores: ENTRADA, SALIDA, TRANSFERENCIA", example = "ENTRADA")
        @NotNull(message = "El tipo de movimiento es obligatorio")
        TipoMovimiento tipo,

        @Schema(description = "Bodega de origen (SALIDA y TRANSFERENCIA)", example = "1")
        Long bodegaOrigenId,

        @Schema(description = "Bodega de destino (ENTRADA y TRANSFERENCIA)", example = "2")
        Long bodegaDestinoId,

        @NotEmpty(message = "Debe incluir al menos un producto")
        @Valid
        List<ItemMovimientoRequestDto> items
) {}