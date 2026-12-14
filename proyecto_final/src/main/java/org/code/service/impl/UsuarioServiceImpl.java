package org.code.service.impl;


import jakarta.persistence.EntityNotFoundException;
import org.code.dto.response.UsuarioResponseDto;
import org.code.mapper.UsuarioMapper;
import org.code.model.Usuario;
import org.code.model.enums.Rol;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.code.repository.UsuarioRepository;
import org.code.service.UsuarioService;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper mapper;
    @Override
    public UsuarioResponseDto cambiarRol(Long id, Rol rol) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado con id " + id));

        String usuarioActual = SecurityContextHolder.getContext().getAuthentication().getName();
        if (usuario.getUsername().equals(usuarioActual)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "No puedes cambiar tu propio rol");
        }

        usuario.setRol(rol);
        return mapper.toResponse(usuarioRepository.save(usuario));
    }

    @Override
    @Transactional(readOnly = true)
    public List<UsuarioResponseDto> listar() {
        return usuarioRepository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

}
