package org.code.service;

import org.code.dto.request.CrearUsuarioRequestDto;
import org.code.dto.response.UsuarioResponseDto;
import org.code.model.enums.Rol;

import java.util.List;

public interface UsuarioService {
    UsuarioResponseDto cambiarRol(Long id, Rol rol);
    List<UsuarioResponseDto> listar();
    UsuarioResponseDto crear(CrearUsuarioRequestDto dto);
}
