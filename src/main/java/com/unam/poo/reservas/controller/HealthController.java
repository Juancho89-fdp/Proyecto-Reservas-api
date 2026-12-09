package com.unam.poo.reservas.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
public class HealthController {

    @GetMapping({"/", "/api/health"})
    public Map<String, Object> health() {
        return Map.of(
                "servicio", "reservas-api",
                "estado", "ACTIVO",
                "version", "1.0.0",
                "timestamp", LocalDateTime.now().toString(),
                "endpoints", Map.of(
                        "usuarios", "/api/usuarios",
                        "salas", "/api/salas",
                        "reservas", "/api/reservas"
                )
        );
    }
}
