package org.code.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.code.model.enums.Rol;

public record CrearUsuarioRequestDto(
        @Schema(description = "Nombre de usuario (3 a 50 caracteres)", example = "carlos")
        @NotBlank(message = "El usuario es obligatorio")
        @Size(min = 3, max = 50, message = "El usuario debe tener entre 3 y 50 caracteres")
        String username,

        @Schema(description = "Contraseña (8 a 72 caracteres)", example = "Clave1234*")
        @NotBlank(message = "La contraseña es obligatoria")
        @Size(min = 8, max = 72, message = "La contraseña debe tener entre 8 y 72 caracteres")
        String password,

        @Schema(description = "Rol del usuario. Valores: ADMIN, EMPLEADO", example = "ADMIN")
        @NotNull(message = "El rol es obligatorio")
        Rol rol
) {}
