package org.code.service.impl;


import jakarta.persistence.EntityNotFoundException;
import org.code.audit.Auditable;
import org.code.dto.response.UsuarioResponseDto;
import org.code.mapper.UsuarioMapper;
import org.code.model.Usuario;
import org.code.model.enums.Rol;
import org.code.model.enums.TipoOperacion;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.code.repository.UsuarioRepository;
import org.code.service.UsuarioService;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.code.dto.request.CrearUsuarioRequestDto;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper mapper;
    private final PasswordEncoder passwordEncoder;
    @Auditable(entidad = Usuario.class, operacion = TipoOperacion.UPDATE)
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

    @Auditable(entidad = Usuario.class, operacion = TipoOperacion.INSERT)
    @Override
    public UsuarioResponseDto crear(CrearUsuarioRequestDto dto) {
        if (usuarioRepository.existsByUsername(dto.username())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El usuario ya existe");
        }
        Usuario usuario = new Usuario();
        usuario.setUsername(dto.username());
        usuario.setPassword(passwordEncoder.encode(dto.password()));
        usuario.setRol(dto.rol());
        return mapper.toResponse(usuarioRepository.save(usuario));
    }

}
