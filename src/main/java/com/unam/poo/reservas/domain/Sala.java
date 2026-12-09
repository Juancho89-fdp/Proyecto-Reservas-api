package com.unam.poo.reservas.domain;

import com.unam.poo.reservas.exception.ReglaNegocioException;

public class Sala extends EntidadBase {

    private String nombre;
    private String ubicacion;
    private int capacidadMaxima;
    private TipoSala tipo;
    private boolean disponible;

    public Sala(String id, String nombre, String ubicacion, int capacidadMaxima, TipoSala tipo) {
        super(id);
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.capacidadMaxima = capacidadMaxima;
        this.tipo = (tipo != null) ? tipo : TipoSala.CUBICULO;
        this.disponible = true;
        validar();
    }

    public Sala(String nombre, String ubicacion, int capacidadMaxima, TipoSala tipo) {
        this(null, nombre, ubicacion, capacidadMaxima, tipo);
    }

    @Override
    public void validar() {
        if (nombre == null || nombre.isBlank()) {
            throw new ReglaNegocioException("El nombre de la sala es obligatorio.");
        }
        if (ubicacion == null || ubicacion.isBlank()) {
            throw new ReglaNegocioException("La ubicacion de la sala es obligatoria.");
        }
        if (capacidadMaxima <= 0) {
            throw new ReglaNegocioException("La capacidad maxima de la sala debe ser mayor a cero.");
        }
    }

    public void verificarDisponibilidadPara(int asistentes) {
        if (!isActivo() || !disponible) {
            throw new ReglaNegocioException("La sala '" + nombre + "' no esta habilitada para reservas.");
        }
        if (asistentes <= 0) {
            throw new ReglaNegocioException("La cantidad de asistentes debe ser al menos 1.");
        }
        if (asistentes > capacidadMaxima) {
            throw new ReglaNegocioException(
                    "La sala '" + nombre + "' tiene capacidad maxima de " + capacidadMaxima
                            + " personas (solicitadas: " + asistentes + ")."
            );
        }
    }

    public void cambiarDisponibilidad(boolean disponible) {
        this.disponible = disponible;
    }

    public String getNombre() {
        return nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public TipoSala getTipo() {
        return tipo;
    }

    public boolean isDisponible() {
        return disponible;
    }
}
