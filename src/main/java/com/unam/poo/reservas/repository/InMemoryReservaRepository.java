package com.unam.poo.reservas.repository;

import com.unam.poo.reservas.domain.Reserva;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryReservaRepository implements ReservaRepository {

    private final Map<String, Reserva> storage = new ConcurrentHashMap<>();

    @Override
    public Reserva guardar(Reserva reserva) {
        storage.put(reserva.getId(), reserva);
        return reserva;
    }

    @Override
    public Optional<Reserva> buscarPorId(String id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Reserva> listarTodas() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public List<Reserva> buscarPorSalaId(String salaId) {
        return storage.values().stream()
                .filter(r -> r.getSala().getId().equals(salaId))
                .toList();
    }

    @Override
    public List<Reserva> buscarPorUsuarioId(String usuarioId) {
        return storage.values().stream()
                .filter(r -> r.getUsuario().getId().equals(usuarioId))
                .toList();
    }
}
