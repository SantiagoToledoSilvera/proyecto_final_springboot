package org.code.service.impl;

import lombok.RequiredArgsConstructor;
import org.code.audit.Auditable;
import org.code.dto.response.AuthResponseDto;
import org.code.dto.request.LoginRequestDto;
import org.code.dto.request.RegisterRequestDto;
import org.code.dto.response.UsuarioResponseDto;
import org.code.mapper.UsuarioMapper;
import org.code.model.Usuario;
import org.code.model.enums.Rol;
import org.code.model.enums.TipoOperacion;
import org.code.repository.UsuarioRepository;
import org.code.security.JwtService;
import org.code.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthServiceImpl implements AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final UsuarioMapper mapper;

    @Auditable(entidad = Usuario.class, operacion = TipoOperacion.INSERT)
    @Override
    public UsuarioResponseDto register(RegisterRequestDto dto) {
        if (usuarioRepository.existsByUsername(dto.username())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El usuario ya existe");
        }
        Usuario usuario = new Usuario();
        usuario.setUsername(dto.username());
        usuario.setPassword(passwordEncoder.encode(dto.password()));
        usuario.setRol(Rol.EMPLEADO);
        return mapper.toResponse(usuarioRepository.save(usuario));
    }

    @Override
    @Transactional(readOnly = true)
    public AuthResponseDto login(LoginRequestDto dto) {
        Usuario usuario = usuarioRepository.findByUsername(dto.username())
                .filter(u -> passwordEncoder.matches(dto.password(), u.getPassword()))
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "Credenciales inválidas"));
        String token = jwtService.generateToken(usuario.getUsername(), usuario.getRol());
        return new AuthResponseDto(token, usuario.getUsername(), usuario.getRol());
    }
}