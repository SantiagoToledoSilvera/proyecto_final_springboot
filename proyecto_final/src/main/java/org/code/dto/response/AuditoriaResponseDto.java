package org.code.dto.response;

import org.code.model.enums.TipoOperacion;

import java.time.LocalDateTime;

public record AuditoriaResponseDto(
        Long id,
        TipoOperacion tipoOperacion,
        LocalDateTime fechaHora,
        String usuario,
        String entidad,
        Long entidadId,
        String valoresAnteriores,
        String valoresNuevos
) {}
