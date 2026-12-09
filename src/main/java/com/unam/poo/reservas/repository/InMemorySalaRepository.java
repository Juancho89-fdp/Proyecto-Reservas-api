package com.unam.poo.reservas.repository;

import com.unam.poo.reservas.domain.Sala;
import com.unam.poo.reservas.domain.TipoSala;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemorySalaRepository implements SalaRepository {

    private final Map<String, Sala> storage = new ConcurrentHashMap<>();

    public InMemorySalaRepository() {
        // Salas precargadas de la Facultad de Ingenieria
        guardar(new Sala("sala-01", "Laboratorio de Electronica A", "Edificio P - Planta Baja", 25, TipoSala.LABORATORIO));
        guardar(new Sala("sala-02", "Cubiculo de Estudio 104", "Biblioteca Anexo - Nivel 1", 6, TipoSala.CUBICULO));
        guardar(new Sala("sala-03", "Sala de Juntas Posgrado", "Edificio Q - Piso 2", 14, TipoSala.SALA_JUNTAS));
    }

    @Override
    public Sala guardar(Sala sala) {
        storage.put(sala.getId(), sala);
        return sala;
    }

    @Override
    public Optional<Sala> buscarPorId(String id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Sala> listarTodas() {
        return new ArrayList<>(storage.values());
    }
}
