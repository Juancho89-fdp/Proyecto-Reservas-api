package com.unam.poo.reservas.repository;

import com.unam.poo.reservas.domain.Reserva;

import java.util.List;
import java.util.Optional;

public interface ReservaRepository {
    Reserva guardar(Reserva reserva);
    Optional<Reserva> buscarPorId(String id);
    List<Reserva> listarTodas();
    List<Reserva> buscarPorSalaId(String salaId);
    List<Reserva> buscarPorUsuarioId(String usuarioId);
}
