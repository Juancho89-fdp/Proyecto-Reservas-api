package com.unam.poo.reservas.repository;

import com.unam.poo.reservas.domain.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository {
    Usuario guardar(Usuario usuario);
    Optional<Usuario> buscarPorId(String id);
    Optional<Usuario> buscarPorMatricula(String matricula);
    List<Usuario> listarTodos();
}
