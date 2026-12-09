package com.unam.poo.reservas.controller;

import com.unam.poo.reservas.domain.Reserva;
import com.unam.poo.reservas.dto.CancelarReservaRequest;
import com.unam.poo.reservas.dto.CrearReservaRequest;
import com.unam.poo.reservas.dto.ReservaResponse;
import com.unam.poo.reservas.service.ReservaService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reservas")
public class ReservaController {

    private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @GetMapping
    public List<ReservaResponse> listarTodas() {
        return reservaService.listarTodas().stream()
                .map(ReservaResponse::fromDomain)
                .toList();
    }

    @GetMapping("/{id}")
    public ReservaResponse obtenerPorId(@PathVariable String id) {
        return ReservaResponse.fromDomain(reservaService.obtenerPorId(id));
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<ReservaResponse> listarPorUsuario(@PathVariable String usuarioId) {
        return reservaService.listarPorUsuario(usuarioId).stream()
                .map(ReservaResponse::fromDomain)
                .toList();
    }

    @GetMapping("/disponibilidad")
    public Map<String, Object> consultarDisponibilidad(
            @RequestParam String salaId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fin) {
        boolean disponible = reservaService.consultarDisponibilidad(salaId, inicio, fin);
        return Map.of(
                "salaId", salaId,
                "inicio", inicio.toString(),
                "fin", fin.toString(),
                "disponible", disponible
        );
    }

    @PostMapping
    public ResponseEntity<ReservaResponse> crear(@RequestBody CrearReservaRequest request) {
        Reserva creada = reservaService.crearReserva(
                request.usuarioId(),
                request.salaId(),
                request.inicio(),
                request.fin(),
                request.cantidadAsistentes(),
                request.motivo()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(ReservaResponse.fromDomain(creada));
    }

    @PatchMapping("/{id}/confirmar")
    public ReservaResponse confirmar(@PathVariable String id) {
        return ReservaResponse.fromDomain(reservaService.confirmarReserva(id));
    }

    @PatchMapping("/{id}/cancelar")
    public ReservaResponse cancelar(@PathVariable String id,
                                    @RequestBody(required = false) CancelarReservaRequest request) {
        String motivo = (request != null) ? request.motivoCancelacion() : null;
        return ReservaResponse.fromDomain(reservaService.cancelarReserva(id, motivo));
    }

    @PatchMapping("/{id}/finalizar")
    public ReservaResponse finalizar(@PathVariable String id) {
        return ReservaResponse.fromDomain(reservaService.finalizarReserva(id));
    }
}
