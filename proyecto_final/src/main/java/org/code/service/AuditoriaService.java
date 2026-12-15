package org.code.service;

import org.code.dto.response.AuditoriaResponseDto;
import org.code.model.enums.TipoOperacion;

import java.util.List;

public interface AuditoriaService {
    List<AuditoriaResponseDto> listar(String usuario, TipoOperacion tipo);
}