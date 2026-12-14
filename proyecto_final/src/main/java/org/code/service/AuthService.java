package org.code.service;

import org.code.dto.response.AuthResponseDto;
import org.code.dto.request.LoginRequestDto;
import org.code.dto.request.RegisterRequestDto;
import org.code.dto.response.UsuarioResponseDto;

public interface AuthService {
    UsuarioResponseDto register(RegisterRequestDto dto);
    AuthResponseDto login(LoginRequestDto dto);
}
