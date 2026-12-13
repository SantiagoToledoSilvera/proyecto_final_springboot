package org.code.mapper;

import org.code.dto.request.BodegaRequestDto;
import org.code.dto.response.BodegaResponseDto;
import org.code.model.Bodega;
import org.springframework.stereotype.Component;

@Component
public class BodegaMapper {

    public Bodega toEntity(BodegaRequestDto dto) {
        Bodega bodega = new Bodega();
        updateEntity(bodega, dto);
        return bodega;
    }

    public BodegaResponseDto toResponse(Bodega bodega) {
        return new BodegaResponseDto(
                bodega.getId(),
                bodega.getNombre(),
                bodega.getUbicacion(),
                bodega.getCapacidad(),
                bodega.getEncargado()
        );
    }

    public void updateEntity(Bodega bodega, BodegaRequestDto dto) {
        bodega.setNombre(dto.nombre());
        bodega.setUbicacion(dto.ubicacion());
        bodega.setCapacidad(dto.capacidad());
        bodega.setEncargado(dto.encargado());
    }
}
