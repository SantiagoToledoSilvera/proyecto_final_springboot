package org.code.mapper;

import org.code.dto.response.UsuarioResponseDto;
import org.code.model.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    public UsuarioResponseDto toResponse(Usuario usuario) {
        return new UsuarioResponseDto(
                usuario.getId(),
                usuario.getUsername(),
                usuario.getRol()
        );
    }

}
