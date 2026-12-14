package org.code.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import org.code.model.enums.Rol;

@Schema(description = "Informacion para el cambio de rol de una cuenta. VALORES: ADMIN, EMPLEADO")
public record CambiarRolRequestDto (

    @Schema(description = "Rol del usuario", example = "ADMIN")
    @NotNull(message = "El rol debe tener un valor")
    Rol rol

    ){}
