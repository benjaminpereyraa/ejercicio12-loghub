package com.programacion.ejercicio12.log.service;

import com.programacion.ejercicio12.application.model.Application;
import com.programacion.ejercicio12.application.repository.ApplicationRepository;
import com.programacion.ejercicio12.exception.ApplicationNotFoundException;
import com.programacion.ejercicio12.exception.InvalidApiKeyException;
import com.programacion.ejercicio12.log.dto.LogRequestDTO;
import com.programacion.ejercicio12.log.dto.LogResponseDTO;
import com.programacion.ejercicio12.log.model.Log;
import com.programacion.ejercicio12.log.repository.LogRepository;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LogService {

    private final LogRepository logRepository;
    private final ApplicationRepository applicationRepository;

    public LogResponseDTO create(LogRequestDTO dto, String apiKey) {

        if (apiKey == null || apiKey.isBlank()) {
            throw new InvalidApiKeyException("La cabecera X-API-KEY es obligatoria");
        }

        Application applicationFromApiKey = applicationRepository.findByApiKey(apiKey)
                .orElseThrow(() -> new InvalidApiKeyException("API Key inválida"));

        Application applicationFromBody = applicationRepository.findById(dto.getAppId())
                .orElseThrow(() -> new ApplicationNotFoundException(
                        "No existe una aplicación con ID: " + dto.getAppId()
                ));

        if (!applicationFromApiKey.getId().equals(applicationFromBody.getId())) {
            throw new InvalidApiKeyException("La API Key no pertenece a la aplicación enviada");
        }

        Log log = Log.builder()
                .message(dto.getMessage())
                .logLevel(dto.getLogLevel())
                .application(applicationFromBody)
                .build();

        Log savedLog = logRepository.save(log);

        return toResponseDTO(savedLog);
    }

    private LogResponseDTO toResponseDTO(Log log) {
        return LogResponseDTO.builder()
                .id(log.getId())
                .message(log.getMessage())
                .logLevel(log.getLogLevel())
                .createdAt(log.getCreatedAt())
                .appId(log.getApplication().getId())
                .appName(log.getApplication().getName())
                .build();
    }

    public List<LogResponseDTO> findAll(Long appId, LocalDateTime from, LocalDateTime to) {

    Specification<Log> spec = (root, query, criteriaBuilder) -> criteriaBuilder.conjunction();

    if (appId != null) {
        spec = spec.and((root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("application").get("id"), appId)
        );
    }

    if (from != null) {
        spec = spec.and((root, query, criteriaBuilder) ->
                criteriaBuilder.greaterThanOrEqualTo(root.get("createdAt"), from)
        );
    }

    if (to != null) {
        spec = spec.and((root, query, criteriaBuilder) ->
                criteriaBuilder.lessThanOrEqualTo(root.get("createdAt"), to)
        );
    }

    return logRepository.findAll(spec)
            .stream()
            .map(this::toResponseDTO)
            .toList();
}
}

