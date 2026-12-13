package org.code.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.code.dto.request.BodegaRequestDto;
import org.code.dto.response.BodegaResponseDto;
import org.code.service.BodegaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bodegas")
@RequiredArgsConstructor
@Tag(name = "Bodegas", description = "Gestión de bodegas")
public class BodegaController {

    private final BodegaService bodegaService;

    @PostMapping
    @Operation(summary = "Crear una bodega")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Bodega creada"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    public ResponseEntity<BodegaResponseDto> crear(@Valid @RequestBody BodegaRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bodegaService.crear(dto));
    }

    @GetMapping
    @Operation(summary = "Listar todas las bodegas")
    @ApiResponse(responseCode = "200", description = "Lista de bodegas")
    public ResponseEntity<List<BodegaResponseDto>> listar() {
        return ResponseEntity.ok(bodegaService.listar());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener una bodega por id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Bodega encontrada"),
            @ApiResponse(responseCode = "404", description = "Bodega no encontrada")
    })
    public ResponseEntity<BodegaResponseDto> obtenerPorId(
            @Parameter(description = "Id de la bodega") @PathVariable Long id) {
        return ResponseEntity.ok(bodegaService.obtenerPorId(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar una bodega")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Bodega actualizada"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "404", description = "Bodega no encontrada")
    })
    public ResponseEntity<BodegaResponseDto> actualizar(
            @Parameter(description = "Id de la bodega") @PathVariable Long id,
            @Valid @RequestBody BodegaRequestDto dto) {
        return ResponseEntity.ok(bodegaService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una bodega")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Bodega eliminada"),
            @ApiResponse(responseCode = "404", description = "Bodega no encontrada"),
            @ApiResponse(responseCode = "409", description = "La bodega tiene inventario o movimientos")
    })
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "Id de la bodega") @PathVariable Long id) {
        bodegaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
