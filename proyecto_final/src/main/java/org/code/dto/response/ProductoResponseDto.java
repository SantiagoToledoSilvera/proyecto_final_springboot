package org.code.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

public record ProductoResponseDto(
        Long id,
        String nombre,
        String categoria,
        BigDecimal precio,
        @Schema(accessMode = Schema.AccessMode.READ_ONLY)
        Integer stock
) {
}
