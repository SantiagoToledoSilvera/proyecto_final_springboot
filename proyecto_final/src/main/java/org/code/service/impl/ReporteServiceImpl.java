package org.code.service.impl;

import lombok.RequiredArgsConstructor;
import org.code.dto.response.ResumenGeneralResponseDto;
import org.code.repository.BodegaRepository;
import org.code.repository.DetalleMovimientoRepository;
import org.code.repository.InventarioBodegaRepository;
import org.code.repository.MovimientoRepository;
import org.code.repository.ProductoRepository;
import org.code.service.ReporteService;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReporteServiceImpl implements ReporteService {

    private static final int UMBRAL_STOCK_BAJO = 10;

    private final BodegaRepository bodegaRepository;
    private final ProductoRepository productoRepository;
    private final MovimientoRepository movimientoRepository;
    private final InventarioBodegaRepository inventarioRepository;
    private final DetalleMovimientoRepository detalleRepository;

    @Override
    public ResumenGeneralResponseDto resumen(int top) {
        if (top < 1 || top > 50) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El parámetro 'top' debe estar entre 1 y 50");
        }
        return new ResumenGeneralResponseDto(
                LocalDateTime.now(),
                bodegaRepository.count(),
                productoRepository.count(),
                movimientoRepository.count(),
                inventarioRepository.totalUnidades(),
                productoRepository.countByStockLessThan(UMBRAL_STOCK_BAJO),
                bodegaRepository.stockPorBodega(),
                detalleRepository.productosMasMovidos(PageRequest.of(0, top))
        );
    }
}