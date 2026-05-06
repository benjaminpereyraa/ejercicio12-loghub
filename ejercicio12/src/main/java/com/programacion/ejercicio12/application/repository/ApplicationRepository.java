package com.programacion.ejercicio12.application.repository;

import com.programacion.ejercicio12.application.model.Application;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

    Optional<Application> findByApiKey(String apiKey);

    boolean existsByApiKey(String apiKey);
}
