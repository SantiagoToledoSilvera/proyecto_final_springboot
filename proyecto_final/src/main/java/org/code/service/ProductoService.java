package org.code.service;

import org.code.dto.request.ProductoRequestDto;
import org.code.dto.response.ProductoResponseDto;

import java.util.List;

public interface ProductoService {
    ProductoResponseDto crear(ProductoRequestDto dto);
    List<ProductoResponseDto> listar();
    ProductoResponseDto obtenerPorId(Long id);
    ProductoResponseDto actualizar(Long id, ProductoRequestDto dto);
    void eliminar(Long id);
    List<ProductoResponseDto> listarStockBajo(int limite);
}
