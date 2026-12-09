package com.unam.poo.reservas.repository;

import com.unam.poo.reservas.domain.RolUsuario;
import com.unam.poo.reservas.domain.Usuario;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryUsuarioRepository implements UsuarioRepository {

    private final Map<String, Usuario> storage = new ConcurrentHashMap<>();

    public InMemoryUsuarioRepository() {
        // Datos iniciales de prueba
        guardar(new Usuario("usr-01", "Juan Carlos Guerrero", "juan.guerrero@ingenieria.unam.edu", "320123456", RolUsuario.ESTUDIANTE));
        guardar(new Usuario("usr-02", "Dr. Miguel Ramirez", "miguel.ramirez@ingenieria.unam.edu", "PROF-001", RolUsuario.PROFESOR));
        guardar(new Usuario("usr-03", "Coordinacion Laboratorios", "admin.labs@ingenieria.unam.edu", "ADM-001", RolUsuario.ADMINISTRADOR));
    }

    @Override
    public Usuario guardar(Usuario usuario) {
        storage.put(usuario.getId(), usuario);
        return usuario;
    }

    @Override
    public Optional<Usuario> buscarPorId(String id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public Optional<Usuario> buscarPorMatricula(String matricula) {
        return storage.values().stream()
                .filter(u -> u.getMatricula().equalsIgnoreCase(matricula))
                .findFirst();
    }

    @Override
    public List<Usuario> listarTodos() {
        return new ArrayList<>(storage.values());
    }
}
