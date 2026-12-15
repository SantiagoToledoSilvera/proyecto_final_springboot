package org.code.dto.response;

import java.time.LocalDateTime;
import java.util.List;

public record ResumenGeneralResponseDto(
        LocalDateTime generadoEn,
        long totalBodegas,
        long totalProductos,
        long totalMovimientos,
        long totalUnidades,
        long productosStockBajo,
        List<StockBodegaDto> stockPorBodega,
        List<ProductoMovidoDto> productosMasMovidos
) {}