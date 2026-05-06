package com.programacion.ejercicio12.log.dto;

import com.programacion.ejercicio12.log.model.LogLevel;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class LogResponseDTO {

    private Long id;
    private String message;
    private LogLevel logLevel;
    private LocalDateTime createdAt;
    private Long appId;
    private String appName;
}