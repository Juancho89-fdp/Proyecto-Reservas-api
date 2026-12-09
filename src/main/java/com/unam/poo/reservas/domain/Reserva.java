package com.unam.poo.reservas.domain;

import com.unam.poo.reservas.exception.ReglaNegocioException;

public class Reserva extends EntidadBase {

    private final Usuario usuario;
    private final Sala sala;
    private final RangoHorario rangoHorario;
    private final int cantidadAsistentes;
    private final String motivo;
    private EstadoReserva estado;
    private String motivoCancelacion;

    public Reserva(Usuario usuario, Sala sala, RangoHorario rangoHorario, int cantidadAsistentes, String motivo) {
        super();
        this.usuario = usuario;
        this.sala = sala;
        this.rangoHorario = rangoHorario;
        this.cantidadAsistentes = cantidadAsistentes;
        this.motivo = (motivo == null || motivo.isBlank()) ? "Actividad academica" : motivo.trim();
        this.estado = EstadoReserva.PENDIENTE;
        validar();
        this.usuario.registrarNuevaReserva();
    }

    @Override
    public void validar() {
        if (usuario == null) {
            throw new ReglaNegocioException("La reserva debe estar asociada a un usuario valido.");
        }
        if (sala == null) {
            throw new ReglaNegocioException("La reserva debe estar asociada a una sala valida.");
        }
        if (rangoHorario == null) {
            throw new ReglaNegocioException("El rango horario de la reserva es obligatorio.");
        }
        rangoHorario.validar();
        sala.verificarDisponibilidadPara(cantidadAsistentes);
    }

    public void confirmar() {
        if (estado == EstadoReserva.CANCELADA) {
            throw new ReglaNegocioException("No se puede confirmar una reserva que ya fue cancelada.");
        }
        if (estado == EstadoReserva.FINALIZADA) {
            throw new ReglaNegocioException("No se puede confirmar una reserva ya finalizada.");
        }
        if (estado == EstadoReserva.CONFIRMADA) {
            throw new ReglaNegocioException("La reserva ya se encuentra confirmada.");
        }
        this.estado = EstadoReserva.CONFIRMADA;
    }

    public void cancelar(String motivoCancelacion) {
        if (estado == EstadoReserva.CANCELADA) {
            throw new ReglaNegocioException("La reserva ya estaba cancelada.");
        }
        if (estado == EstadoReserva.FINALIZADA) {
            throw new ReglaNegocioException("No se puede cancelar una reserva que ya finalizo.");
        }
        this.estado = EstadoReserva.CANCELADA;
        this.motivoCancelacion = (motivoCancelacion == null || motivoCancelacion.isBlank())
                ? "Cancelada por el usuario"
                : motivoCancelacion.trim();
        this.usuario.liberarReserva();
    }

    public void finalizar() {
        if (estado != EstadoReserva.CONFIRMADA) {
            throw new ReglaNegocioException("Solo se pueden finalizar reservas que esten confirmadas.");
        }
        this.estado = EstadoReserva.FINALIZADA;
        this.usuario.liberarReserva();
    }

    public boolean ocupaEspacio() {
        return estado == EstadoReserva.PENDIENTE || estado == EstadoReserva.CONFIRMADA;
    }

    public boolean conflictaCon(Sala otraSala, RangoHorario otroHorario) {
        if (!ocupaEspacio()) {
            return false;
        }
        if (!this.sala.getId().equals(otraSala.getId())) {
            return false;
        }
        return this.rangoHorario.seSolapaCon(otroHorario);
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Sala getSala() {
        return sala;
    }

    public RangoHorario getRangoHorario() {
        return rangoHorario;
    }

    public int getCantidadAsistentes() {
        return cantidadAsistentes;
    }

    public String getMotivo() {
        return motivo;
    }

    public EstadoReserva getEstado() {
        return estado;
    }

    public String getMotivoCancelacion() {
        return motivoCancelacion;
    }
}
