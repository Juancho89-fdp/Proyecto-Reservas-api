package com.unam.poo.reservas.controller;

import com.unam.poo.reservas.domain.Sala;
import com.unam.poo.reservas.dto.CrearSalaRequest;
import com.unam.poo.reservas.service.SalaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salas")
public class SalaController {

    private final SalaService salaService;

    public SalaController(SalaService salaService) {
        this.salaService = salaService;
    }

    @GetMapping
    public List<Sala> listar() {
        return salaService.listarSalas();
    }

    @GetMapping("/{id}")
    public Sala obtenerPorId(@PathVariable String id) {
        return salaService.obtenerPorId(id);
    }

    @PostMapping
    public ResponseEntity<Sala> crear(@RequestBody CrearSalaRequest request) {
        Sala creada = salaService.crearSala(
                request.nombre(),
                request.ubicacion(),
                request.capacidadMaxima(),
                request.tipo()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @PatchMapping("/{id}/disponibilidad")
    public Sala cambiarDisponibilidad(@PathVariable String id, @RequestParam boolean disponible) {
        return salaService.actualizarDisponibilidad(id, disponible);
    }
}
