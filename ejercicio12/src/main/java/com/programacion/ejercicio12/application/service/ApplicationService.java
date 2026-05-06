package com.programacion.ejercicio12.application.service;

import com.programacion.ejercicio12.application.dto.ApplicationRequestDTO;
import com.programacion.ejercicio12.application.dto.ApplicationResponseDTO;
import com.programacion.ejercicio12.application.model.Application;
import com.programacion.ejercicio12.application.repository.ApplicationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ApplicationService {

    private final ApplicationRepository applicationRepository;

    public ApplicationResponseDTO create(ApplicationRequestDTO dto) {

        Application application = Application.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .responsibleEmail(dto.getResponsibleEmail())
                .build();

        Application savedApplication = applicationRepository.save(application);

        return toResponseDTO(savedApplication);
    }

    public List<ApplicationResponseDTO> findAll() {
        return applicationRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    private ApplicationResponseDTO toResponseDTO(Application application) {
        return ApplicationResponseDTO.builder()
                .id(application.getId())
                .name(application.getName())
                .description(application.getDescription())
                .responsibleEmail(application.getResponsibleEmail())
                .apiKey(application.getApiKey())
                .createdAt(application.getCreatedAt())
                .build();
    }
}