package com.unam.poo.reservas.controller;

import com.unam.poo.reservas.domain.Usuario;
import com.unam.poo.reservas.dto.CrearUsuarioRequest;
import com.unam.poo.reservas.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public List<Usuario> listar() {
        return usuarioService.listarUsuarios();
    }

    @GetMapping("/{id}")
    public Usuario obtenerPorId(@PathVariable String id) {
        return usuarioService.obtenerPorId(id);
    }

    @PostMapping
    public ResponseEntity<Usuario> registrar(@RequestBody CrearUsuarioRequest request) {
        Usuario creado = usuarioService.registrarUsuario(
                request.nombre(),
                request.correo(),
                request.matricula(),
                request.rol()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }
}
