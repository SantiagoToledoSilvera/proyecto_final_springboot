package org.code.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "Datos para agregar o editar una bodega")
public record BodegaRequestDto(

        @Schema(description = "Nombre de la bodega", example = "Bodegas Jimenez")
        @NotBlank(message = "El nombre debe tener un valor")
        @Size(min = 2, max = 100, message = "El nombre debe estar en 2 y 100 caracteres")
        String nombre,

        @Schema(description = "Ubicacion de la bodega", example = "Calle 13 #12 25")
        @NotBlank(message = "La categoria debe tener un valor")
        @Size(min = 2, max = 150, message = "La categoria debe estar entre 2 y 150 caracteres")
        String categoria,

        @Schema(description = "Capacidad de la bodega(Cantidad de unidades)", example = "10000")
        @NotNull(message = "La capacidad de la bodega no puede ser nulo")
        @Min(1)
        @Positive(message = "La capacidad de la bodega debe ser positivo")
        Integer capacidad,

        @Schema(description = "Encargado de la bodega(Manager)", example = "Carlos Castillo")
        @NotBlank(message = "El encargado de la bodega no puede ser nulo")
        @Size(min = 2, max = 100, message = "El nombre del encargado debe estar entre 2 y 150 caracteres")
        @Positive(message = "La capacidad de la bodega debe ser positivo")
        String encargado
)
{}
