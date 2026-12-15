package org.code.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record ItemMovimientoRequestDto(
        @Schema(description = "Id del producto", example = "1")
        @NotNull(message = "El producto es obligatorio")
        Long productoId,

        @Schema(description = "Cantidad de unidades (mínimo 1)", example = "10")
        @NotNull(message = "La cantidad es obligatoria")
        @Min(value = 1, message = "La cantidad debe ser al menos 1")
        Integer cantidad
) {}
