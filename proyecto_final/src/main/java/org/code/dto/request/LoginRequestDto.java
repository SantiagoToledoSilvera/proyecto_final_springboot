package org.code.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Informacion para la ingresar con una cuenta")
public record LoginRequestDto(
        @Schema(description = "Nombre de usuario", example = "admin")
        @NotBlank(message = "El usuario es obligatorio")
        String username,

        @Schema(description = "Contraseña", example = "Admin123*")
        @NotBlank(message = "La contraseña es obligatoria")
        String password
) {}


