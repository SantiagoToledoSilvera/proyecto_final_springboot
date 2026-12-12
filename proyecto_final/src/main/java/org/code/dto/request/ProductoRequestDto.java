package org.code.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

@Schema(description = "Datos para agregar o editar un producto")
public record ProductoRequestDto(

        @Schema(description = "Nombre del producto", example = "Plato")
        @NotBlank(message = "El nombre debe tener un valor")
        @Size(min = 2, max = 100, message = "El nombre debe estar en 2 y 100 caracteres")
        String nombre,

        @Schema(description = "Categoria del producto", example = "Utensilios")
        @NotBlank(message = "La categoria debe tener un valor")
        @Size(min = 2, max = 50, message = "La categoria debe estar entre 2 y 50 caracteres")
        String categoria,

        @Schema(description = "Precio del producto (maximo 5 digitos)", example = "75000")
        @NotNull(message = "El precio de compra no puede ser nulo")
        @Digits(integer = 5, fraction = 0, message = "No se acepta precio de venta de mas de 5 digitos")
        @Positive(message = "El precio de venta debe ser positivo")
        BigDecimal precio
)
{}
