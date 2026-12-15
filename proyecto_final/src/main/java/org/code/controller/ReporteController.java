package org.code.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.code.dto.response.ResumenGeneralResponseDto;
import org.code.service.ReporteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reportes")
@RequiredArgsConstructor
@Tag(name = "Reportes", description = "Resumen general del inventario")
public class ReporteController {

    private final ReporteService reporteService;

    @GetMapping("/resumen")
    @Operation(summary = "Resumen general",
            description = "Totales, stock por bodega y los productos con más unidades movidas")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Resumen generado"),
            @ApiResponse(responseCode = "400", description = "Parámetro 'top' fuera de rango"),
            @ApiResponse(responseCode = "401", description = "No autenticado")
    })
    public ResponseEntity<ResumenGeneralResponseDto> resumen(
            @Parameter(description = "Cantidad de productos más movidos a mostrar (1 a 50)")
            @RequestParam(defaultValue = "5") int top) {
        return ResponseEntity.ok(reporteService.resumen(top));
    }
}