package com.unam.poo.reservas.dto;

import com.unam.poo.reservas.domain.TipoSala;

public record CrearSalaRequest(
        String nombre,
        String ubicacion,
        int capacidadMaxima,
        TipoSala tipo
) {}
