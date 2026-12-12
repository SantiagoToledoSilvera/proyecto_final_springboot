package org.code.dto.response;

public record BodegaResponseDto (
        Long id,
        String nombre,
        String ubicacion,
        Integer capacidad,
        String encargado
){}
