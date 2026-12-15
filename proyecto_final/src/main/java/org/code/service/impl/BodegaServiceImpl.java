package org.code.service.impl;

import lombok.RequiredArgsConstructor;
import org.code.audit.Auditable;
import org.code.dto.request.BodegaRequestDto;
import org.code.dto.response.BodegaResponseDto;
import jakarta.persistence.EntityNotFoundException;
import org.code.mapper.BodegaMapper;
import org.code.model.Bodega;
import org.code.model.enums.TipoOperacion;
import org.code.repository.BodegaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.code.repository.InventarioBodegaRepository;
import org.code.repository.MovimientoRepository;
import org.code.service.BodegaService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BodegaServiceImpl implements BodegaService {

    private final BodegaRepository bodegaRepository;
    private final InventarioBodegaRepository inventarioRepository;
    private final MovimientoRepository movimientoRepository;
    private final BodegaMapper mapper;

    @Auditable(entidad = Bodega.class, operacion = TipoOperacion.INSERT)
    @Override
    public BodegaResponseDto crear(BodegaRequestDto dto) {
        Bodega bodega = mapper.toEntity(dto);
        return mapper.toResponse(bodegaRepository.save(bodega));
    }

    @Override
    @Transactional(readOnly = true)
    public List<BodegaResponseDto> listar() {
        return bodegaRepository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public BodegaResponseDto obtenerPorId(Long id) {
        return mapper.toResponse(buscar(id));
    }

    @Auditable(entidad = Bodega.class, operacion = TipoOperacion.UPDATE)
    @Override
    public BodegaResponseDto actualizar(Long id, BodegaRequestDto dto) {
        Bodega bodega = buscar(id);
        mapper.updateEntity(bodega, dto);
        return mapper.toResponse(bodegaRepository.save(bodega));
    }

    @Auditable(entidad = Bodega.class, operacion = TipoOperacion.DELETE)
    @Override
    public void eliminar(Long id) {
        Bodega bodega = buscar(id);
        if (inventarioRepository.existsByBodegaId(id)
                || movimientoRepository.existsByBodegaOrigenIdOrBodegaDestinoId(id, id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar la bodega " + id + " porque tiene inventario o movimientos asociados");
        }
        bodegaRepository.delete(bodega);
    }

    private Bodega buscar(Long id) {
        return bodegaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Bodega no encontrada con id " + id));
    }
}
