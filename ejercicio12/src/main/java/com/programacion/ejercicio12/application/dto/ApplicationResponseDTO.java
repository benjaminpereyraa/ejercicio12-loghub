package com.programacion.ejercicio12.application.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ApplicationResponseDTO {

    private Long id;
    private String name;
    private String description;
    private String responsibleEmail;
    private String apiKey;
    private LocalDateTime createdAt;
}
