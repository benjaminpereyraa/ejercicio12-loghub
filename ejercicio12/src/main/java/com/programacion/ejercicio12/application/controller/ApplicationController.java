package com.programacion.ejercicio12.application.controller;

import com.programacion.ejercicio12.application.dto.ApplicationRequestDTO;
import com.programacion.ejercicio12.application.dto.ApplicationResponseDTO;
import com.programacion.ejercicio12.application.service.ApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/applications")
@RequiredArgsConstructor
@Tag(name = "Applications", description = "Gestión de aplicaciones registradas en LogHub")
public class ApplicationController {

    private final ApplicationService applicationService;

    @PostMapping
    @Operation(
            summary = "Registrar una aplicación",
            description = "Registra una nueva aplicación cliente y genera automáticamente una API Key"
    )
    @ApiResponse(responseCode = "201", description = "Aplicación registrada correctamente")
    @ApiResponse(responseCode = "400", description = "Datos inválidos")
    public ResponseEntity<ApplicationResponseDTO> create(
            @Valid @RequestBody ApplicationRequestDTO dto
    ) {
        ApplicationResponseDTO response = applicationService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    @Operation(
            summary = "Listar aplicaciones",
            description = "Devuelve todas las aplicaciones registradas en LogHub"
    )
    @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente")
    public ResponseEntity<List<ApplicationResponseDTO>> findAll() {
        List<ApplicationResponseDTO> response = applicationService.findAll();
        return ResponseEntity.ok(response);
    }
}