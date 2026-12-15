package org.code.service;

import org.code.dto.request.MovimientoRequestDto;
import org.code.dto.response.MovimientoResponseDto;

import java.time.LocalDate;
import java.util.List;

public interface MovimientoService {
    MovimientoResponseDto registrar(MovimientoRequestDto dto);
    List<MovimientoResponseDto> listar();
    MovimientoResponseDto obtenerPorId(Long id);
    List<MovimientoResponseDto> listarPorRango(LocalDate desde, LocalDate hasta);
}
