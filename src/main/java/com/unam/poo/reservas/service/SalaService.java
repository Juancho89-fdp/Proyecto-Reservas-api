package com.unam.poo.reservas.service;

import com.unam.poo.reservas.domain.Sala;
import com.unam.poo.reservas.domain.TipoSala;
import com.unam.poo.reservas.exception.EntidadNoEncontradaException;
import com.unam.poo.reservas.repository.SalaRepository;

import java.util.List;

public class SalaService {

    private final SalaRepository salaRepository;

    public SalaService(SalaRepository salaRepository) {
        this.salaRepository = salaRepository;
    }

    public Sala crearSala(String nombre, String ubicacion, int capacidadMaxima, TipoSala tipo) {
        Sala sala = new Sala(nombre, ubicacion, capacidadMaxima, tipo);
        return salaRepository.guardar(sala);
    }

    public List<Sala> listarSalas() {
        return salaRepository.listarTodas();
    }

    public Sala obtenerPorId(String id) {
        return salaRepository.buscarPorId(id)
                .orElseThrow(() -> new EntidadNoEncontradaException("No se encontro la sala con ID: " + id));
    }

    public Sala actualizarDisponibilidad(String id, boolean disponible) {
        Sala sala = obtenerPorId(id);
        sala.cambiarDisponibilidad(disponible);
        return salaRepository.guardar(sala);
    }
}
