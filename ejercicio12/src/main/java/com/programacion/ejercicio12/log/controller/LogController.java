package com.programacion.ejercicio12.log.controller;

import com.programacion.ejercicio12.log.dto.LogRequestDTO;
import com.programacion.ejercicio12.log.dto.LogResponseDTO;
import com.programacion.ejercicio12.log.service.LogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/logs")
@RequiredArgsConstructor
@Tag(name = "Logs", description = "Gestión de logs registrados por aplicaciones")
public class LogController {

    private final LogService logService;

    @PostMapping
    @Operation(
            summary = "Registrar un log",
            description = "Registra un nuevo log enviado por una aplicación registrada. Requiere la cabecera X-API-KEY"
    )
    @ApiResponse(responseCode = "201", description = "Log registrado correctamente")
    @ApiResponse(responseCode = "400", description = "Datos inválidos")
    @ApiResponse(responseCode = "401", description = "API Key inválida o ausente")
    @ApiResponse(responseCode = "404", description = "Aplicación no encontrada")
    public ResponseEntity<LogResponseDTO> create(
            @RequestHeader(value = "X-API-KEY", required = false) String apiKey,
            @Valid @RequestBody LogRequestDTO dto
    ) {
        LogResponseDTO response = logService.create(dto, apiKey);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
@Operation(
        summary = "Consultar logs",
        description = "Devuelve los logs registrados. Permite filtrar por ID de aplicación y rango de fechas"
)
@ApiResponse(responseCode = "200", description = "Logs obtenidos correctamente")
public ResponseEntity<List<LogResponseDTO>> findAll(
        @RequestParam(required = false) Long appId,

        @RequestParam(required = false)
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
        LocalDateTime from,

        @RequestParam(required = false)
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
        LocalDateTime to
) {
    List<LogResponseDTO> response = logService.findAll(appId, from, to);
    return ResponseEntity.ok(response);
}
}