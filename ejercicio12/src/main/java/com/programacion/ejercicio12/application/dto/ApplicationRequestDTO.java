package com.programacion.ejercicio12.application.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ApplicationRequestDTO {

    @NotBlank(message = "El nombre de la aplicación es obligatorio")
    private String name;

    @NotBlank(message = "La descripción es obligatoria")
    private String description;

    @NotBlank(message = "El correo del responsable es obligatorio")
    @Email(message = "El correo debe tener un formato válido")
    private String responsibleEmail;
}