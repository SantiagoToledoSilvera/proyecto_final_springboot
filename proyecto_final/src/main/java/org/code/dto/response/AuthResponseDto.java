package org.code.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import org.code.model.enums.Rol;

@Schema(description = "Verificacion de autorizacion")
public record AuthResponseDto(
        @Schema(description = "Token JWT para el botón Authorize") String token,
        String username,
        Rol rol
) {}
