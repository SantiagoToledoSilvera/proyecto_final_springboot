package org.code.service;

import org.code.dto.request.BodegaRequestDto;
import org.code.dto.response.BodegaResponseDto;
import java.util.List;

public interface BodegaService {
    BodegaResponseDto crear(BodegaRequestDto dto);
    List<BodegaResponseDto> listar();
    BodegaResponseDto obtenerPorId(Long id);
    BodegaResponseDto actualizar(Long id, BodegaRequestDto dto);
    void eliminar(Long id);
}
