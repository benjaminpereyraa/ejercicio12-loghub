package com.programacion.ejercicio12.log.dto;

import com.programacion.ejercicio12.log.model.LogLevel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LogRequestDTO {

    @NotBlank(message = "El mensaje del log es obligatorio")
    private String message;

    @NotNull(message = "El nivel del log es obligatorio")
    private LogLevel logLevel;

    @NotNull(message = "El ID de la aplicación es obligatorio")
    private Long appId;
}