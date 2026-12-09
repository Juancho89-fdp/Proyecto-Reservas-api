package com.unam.poo.reservas.dto;

import com.unam.poo.reservas.domain.EstadoReserva;
import com.unam.poo.reservas.domain.Reserva;

import java.time.LocalDateTime;

public record ReservaResponse(
        String id,
        String usuarioId,
        String usuarioNombre,
        String salaId,
        String salaNombre,
        LocalDateTime inicio,
        LocalDateTime fin,
        long duracionMinutos,
        int cantidadAsistentes,
        String motivo,
        EstadoReserva estado,
        String motivoCancelacion
) {
    public static ReservaResponse fromDomain(Reserva r) {
        return new ReservaResponse(
                r.getId(),
                r.getUsuario().getId(),
                r.getUsuario().getNombre(),
                r.getSala().getId(),
                r.getSala().getNombre(),
                r.getRangoHorario().getInicio(),
                r.getRangoHorario().getFin(),
                r.getRangoHorario().duracionEnMinutos(),
                r.getCantidadAsistentes(),
                r.getMotivo(),
                r.getEstado(),
                r.getMotivoCancelacion()
        );
    }
}
