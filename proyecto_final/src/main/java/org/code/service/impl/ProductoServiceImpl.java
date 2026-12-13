package org.code.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.code.dto.request.ProductoRequestDto;
import org.code.dto.response.ProductoResponseDto;
import org.code.mapper.ProductoMapper;
import org.code.model.Producto;
import org.code.repository.DetalleMovimientoRepository;
import org.code.repository.InventarioBodegaRepository;
import org.code.repository.ProductoRepository;
import org.code.service.ProductoService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;
    private final InventarioBodegaRepository inventarioRepository;
    private final DetalleMovimientoRepository detalleRepository;
    private final ProductoMapper mapper;

    @Override
    public ProductoResponseDto crear(ProductoRequestDto dto) {
        Producto producto = mapper.toEntity(dto);
        return mapper.toResponse(productoRepository.save(producto));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoResponseDto> listar() {
        return productoRepository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ProductoResponseDto obtenerPorId(Long id) {
        return mapper.toResponse(buscar(id));
    }

    @Override
    public ProductoResponseDto actualizar(Long id, ProductoRequestDto dto) {
        Producto producto = buscar(id);
        mapper.updateEntity(producto, dto);
        return mapper.toResponse(productoRepository.save(producto));
    }

    @Override
    public void eliminar(Long id) {
        Producto producto = buscar(id);
        if (inventarioRepository.existsByProductoId(id)
                || detalleRepository.existsByProductoId(id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el producto " + id + " porque tiene inventario o movimientos asociados");
        }
        productoRepository.delete(producto);
    }

    private Producto buscar(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Producto no encontrado con id " + id));
    }
}
