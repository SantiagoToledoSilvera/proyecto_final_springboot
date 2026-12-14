package org.code.dto.response;

import org.code.model.enums.Rol;

public record UsuarioResponseDto(
        Long id,
        String username,
        Rol rol
) {
}
