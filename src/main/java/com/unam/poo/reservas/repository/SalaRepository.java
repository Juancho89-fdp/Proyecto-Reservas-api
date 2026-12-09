package com.unam.poo.reservas.repository;

import com.unam.poo.reservas.domain.Sala;

import java.util.List;
import java.util.Optional;

public interface SalaRepository {
    Sala guardar(Sala sala);
    Optional<Sala> buscarPorId(String id);
    List<Sala> listarTodas();
}
