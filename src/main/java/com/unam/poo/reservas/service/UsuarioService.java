package com.unam.poo.reservas.service;

import com.unam.poo.reservas.domain.RolUsuario;
import com.unam.poo.reservas.domain.Usuario;
import com.unam.poo.reservas.exception.EntidadNoEncontradaException;
import com.unam.poo.reservas.exception.ReglaNegocioException;
import com.unam.poo.reservas.repository.UsuarioRepository;

import java.util.List;

public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario registrarUsuario(String nombre, String correo, String matricula, RolUsuario rol) {
        usuarioRepository.buscarPorMatricula(matricula).ifPresent(existente -> {
            throw new ReglaNegocioException("Ya existe un usuario registrado con la matricula: " + matricula);
        });
        Usuario nuevo = new Usuario(nombre, correo, matricula, rol);
        return usuarioRepository.guardar(nuevo);
    }

    public List<Usuario> listarUsuarios() {
        return usuarioRepository.listarTodos();
    }

    public Usuario obtenerPorId(String id) {
        return usuarioRepository.buscarPorId(id)
                .orElseThrow(() -> new EntidadNoEncontradaException("No se encontro el usuario con ID: " + id));
    }
}
