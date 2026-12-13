package org.code.mapper;

import org.code.dto.request.ProductoRequestDto;
import org.code.dto.response.ProductoResponseDto;
import org.code.model.Producto;
import org.springframework.stereotype.Component;

@Component
public class ProductoMapper {

    public Producto toEntity(ProductoRequestDto dto) {
        Producto producto = new Producto();
        updateEntity(producto, dto);
        return producto;
    }

    public ProductoResponseDto toResponse(Producto producto) {
        return new ProductoResponseDto(
                producto.getId(),
                producto.getNombre(),
                producto.getCategoria(),
                producto.getPrecio(),
                producto.getStock()
        );
    }

    public void updateEntity(Producto producto, ProductoRequestDto dto) {
        producto.setNombre(dto.nombre());
        producto.setCategoria(dto.categoria());
        producto.setPrecio(dto.precio());
    }

}
