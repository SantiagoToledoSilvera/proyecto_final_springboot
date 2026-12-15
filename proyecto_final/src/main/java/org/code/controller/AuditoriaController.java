package org.code.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.code.dto.response.AuditoriaResponseDto;
import org.code.model.enums.TipoOperacion;
import org.code.service.AuditoriaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/auditorias")
@RequiredArgsConstructor
@Tag(name = "Auditoría", description = "Registro de cambios realizados por cada usuario")
public class AuditoriaController {

    private final AuditoriaService auditoriaService;

    @GetMapping
    @Operation(summary = "Listar auditorías",
            description = "Sin filtros devuelve todas. Se puede filtrar por usuario, por tipo de operación o por ambos.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de auditorías (la más reciente primero)"),
            @ApiResponse(responseCode = "400", description = "Tipo de operación inválido"),
            @ApiResponse(responseCode = "401", description = "No autenticado")
    })
    public ResponseEntity<List<AuditoriaResponseDto>> listar(
            @Parameter(description = "Nombre de usuario que hizo el cambio") @RequestParam(required = false) String usuario,
            @Parameter(description = "INSERT, UPDATE o DELETE") @RequestParam(required = false) TipoOperacion tipo) {
        return ResponseEntity.ok(auditoriaService.listar(usuario, tipo));
    }
}