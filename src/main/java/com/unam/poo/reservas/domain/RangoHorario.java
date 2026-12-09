package com.unam.poo.reservas.domain;

import com.unam.poo.reservas.exception.ReglaNegocioException;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Objeto de Valor (Value Object) inmutable que encapsula un intervalo de tiempo
 * y sus reglas de validacion y solapamiento.
 */
public final class RangoHorario implements Validable {

    private static final long MAX_HORAS_RESERVA = 4;

    private final LocalDateTime inicio;
    private final LocalDateTime fin;

    public RangoHorario(LocalDateTime inicio, LocalDateTime fin) {
        this.inicio = inicio;
        this.fin = fin;
        validar();
    }

    @Override
    public void validar() {
        if (inicio == null || fin == null) {
            throw new ReglaNegocioException("Las fechas de inicio y fin son obligatorias.");
        }
        if (!fin.isAfter(inicio)) {
            throw new ReglaNegocioException("La fecha de fin debe ser posterior a la fecha de inicio.");
        }
        long minutos = Duration.between(inicio, fin).toMinutes();
        if (minutos < 30) {
            throw new ReglaNegocioException("La duracion minima de una reserva es de 30 minutos.");
        }
        if (minutos > MAX_HORAS_RESERVA * 60) {
            throw new ReglaNegocioException("La duracion maxima permitida es de " + MAX_HORAS_RESERVA + " horas.");
        }
    }

    public boolean seSolapaCon(RangoHorario otro) {
        Objects.requireNonNull(otro, "El rango horario a comparar no puede ser nulo.");
        return this.inicio.isBefore(otro.fin) && this.fin.isAfter(otro.inicio);
    }

    public long duracionEnMinutos() {
        return Duration.between(inicio, fin).toMinutes();
    }

    public LocalDateTime getInicio() {
        return inicio;
    }

    public LocalDateTime getFin() {
        return fin;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof RangoHorario that)) return false;
        return Objects.equals(inicio, that.inicio) && Objects.equals(fin, that.fin);
    }

    @Override
    public int hashCode() {
        return Objects.hash(inicio, fin);
    }
}
