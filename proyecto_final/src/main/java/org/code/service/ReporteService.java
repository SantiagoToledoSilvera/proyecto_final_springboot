package org.code.service;

import org.code.dto.response.ResumenGeneralResponseDto;

public interface ReporteService {
    ResumenGeneralResponseDto resumen(int top);
}