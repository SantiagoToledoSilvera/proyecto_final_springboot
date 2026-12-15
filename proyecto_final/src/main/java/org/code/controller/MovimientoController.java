package org.code.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.code.dto.request.MovimientoRequestDto;
import org.code.dto.response.MovimientoResponseDto;
import org.code.service.MovimientoService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/movimientos")
@RequiredArgsConstructor
@Tag(name = "Movimientos", description = "Entradas, salidas y transferencias de inventario")
public class MovimientoController {

    private final MovimientoService movimientoService;

    @PostMapping
    @Operation(summary = "Registrar un movimiento",
            description = "ENTRADA solo con bodega destino, SALIDA solo con bodega origen, "
                    + "TRANSFERENCIA con ambas. El usuario responsable es el del token.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Movimiento registrado"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o combinación de bodegas incorrecta"),
            @ApiResponse(responseCode = "401", description = "No autenticado"),
            @ApiResponse(responseCode = "404", description = "Bodega o producto no encontrado"),
            @ApiResponse(responseCode = "409", description = "Stock insuficiente o capacidad excedida")
    })
    public ResponseEntity<MovimientoResponseDto> registrar(@Valid @RequestBody MovimientoRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(movimientoService.registrar(dto));
    }

    @GetMapping
    @Operation(summary = "Listar movimientos (el más reciente primero)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de movimientos"),
            @ApiResponse(responseCode = "401", description = "No autenticado")
    })
    public ResponseEntity<List<MovimientoResponseDto>> listar() {
        return ResponseEntity.ok(movimientoService.listar());
    }

    @GetMapping("/rango")
    @Operation(summary = "Movimientos por rango de fechas",
            description = "Incluye ambos días completos. Formato de fecha: yyyy-MM-dd")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Movimientos del rango (el más reciente primero)"),
            @ApiResponse(responseCode = "400", description = "Fechas faltantes, mal escritas o invertidas")
    })
    public ResponseEntity<List<MovimientoResponseDto>> listarPorRango(
            @Parameter(description = "Fecha inicial", example = "2026-12-01")
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @Parameter(description = "Fecha final", example = "2026-12-31")
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta) {
        return ResponseEntity.ok(movimientoService.listarPorRango(desde, hasta));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un movimiento por id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Movimiento encontrado"),
            @ApiResponse(responseCode = "401", description = "No autenticado"),
            @ApiResponse(responseCode = "404", description = "Movimiento no encontrado")
    })
    public ResponseEntity<MovimientoResponseDto> obtenerPorId(
            @Parameter(description = "Id del movimiento") @PathVariable Long id) {
        return ResponseEntity.ok(movimientoService.obtenerPorId(id));
    }
}