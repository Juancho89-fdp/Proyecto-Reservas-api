package com.unam.poo.reservas.service;

import com.unam.poo.reservas.domain.RangoHorario;
import com.unam.poo.reservas.domain.Reserva;
import com.unam.poo.reservas.domain.Sala;
import com.unam.poo.reservas.domain.Usuario;
import com.unam.poo.reservas.exception.ConflictoHorarioException;
import com.unam.poo.reservas.exception.EntidadNoEncontradaException;
import com.unam.poo.reservas.repository.ReservaRepository;

import java.time.LocalDateTime;
import java.util.List;

public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final UsuarioService usuarioService;
    private final SalaService salaService;

    public ReservaService(ReservaRepository reservaRepository, UsuarioService usuarioService, SalaService salaService) {
        this.reservaRepository = reservaRepository;
        this.usuarioService = usuarioService;
        this.salaService = salaService;
    }

    public Reserva crearReserva(String usuarioId, String salaId, LocalDateTime inicio, LocalDateTime fin,
                                int cantidadAsistentes, String motivo) {
        Usuario usuario = usuarioService.obtenerPorId(usuarioId);
        Sala sala = salaService.obtenerPorId(salaId);
        RangoHorario horario = new RangoHorario(inicio, fin);

        // Validar que no exista empalme con otra reserva activa en la misma sala
        List<Reserva> reservasDeSala = reservaRepository.buscarPorSalaId(sala.getId());
        for (Reserva existente : reservasDeSala) {
            if (existente.conflictaCon(sala, horario)) {
                throw new ConflictoHorarioException(
                        "La sala '" + sala.getNombre() + "' ya esta reservada en ese horario (Reserva ID: "
                                + existente.getId() + ")."
                );
            }
        }

        Reserva nuevaReserva = new Reserva(usuario, sala, horario, cantidadAsistentes, motivo);
        return reservaRepository.guardar(nuevaReserva);
    }

    public boolean consultarDisponibilidad(String salaId, LocalDateTime inicio, LocalDateTime fin) {
        Sala sala = salaService.obtenerPorId(salaId);
        RangoHorario horario = new RangoHorario(inicio, fin);
        if (!sala.isActivo() || !sala.isDisponible()) {
            return false;
        }
        return reservaRepository.buscarPorSalaId(sala.getId()).stream()
                .noneMatch(r -> r.conflictaCon(sala, horario));
    }

    public Reserva confirmarReserva(String reservaId) {
        Reserva reserva = obtenerPorId(reservaId);
        reserva.confirmar();
        return reservaRepository.guardar(reserva);
    }

    public Reserva cancelarReserva(String reservaId, String motivoCancelacion) {
        Reserva reserva = obtenerPorId(reservaId);
        reserva.cancelar(motivoCancelacion);
        return reservaRepository.guardar(reserva);
    }

    public Reserva finalizarReserva(String reservaId) {
        Reserva reserva = obtenerPorId(reservaId);
        reserva.finalizar();
        return reservaRepository.guardar(reserva);
    }

    public List<Reserva> listarTodas() {
        return reservaRepository.listarTodas();
    }

    public List<Reserva> listarPorUsuario(String usuarioId) {
        usuarioService.obtenerPorId(usuarioId);
        return reservaRepository.buscarPorUsuarioId(usuarioId);
    }

    public Reserva obtenerPorId(String id) {
        return reservaRepository.buscarPorId(id)
                .orElseThrow(() -> new EntidadNoEncontradaException("No se encontro la reserva con ID: " + id));
    }
}
