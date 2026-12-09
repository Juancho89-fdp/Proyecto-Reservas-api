package com.unam.poo.reservas.dto;

import java.time.LocalDateTime;

public record CrearReservaRequest(
        String usuarioId,
        String salaId,
        LocalDateTime inicio,
        LocalDateTime fin,
        int cantidadAsistentes,
        String motivo
) {}
