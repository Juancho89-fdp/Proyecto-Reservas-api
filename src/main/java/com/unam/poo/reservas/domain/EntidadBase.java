package com.unam.poo.reservas.domain;

import java.time.LocalDateTime;
import java.util.UUID;

public abstract class EntidadBase implements Identificable, Validable {

    private final String id;
    private final LocalDateTime fechaCreacion;
    private boolean activo;

    protected EntidadBase() {
        this.id = UUID.randomUUID().toString().substring(0, 8);
        this.fechaCreacion = LocalDateTime.now();
        this.activo = true;
    }

    protected EntidadBase(String id) {
        this.id = (id == null || id.isBlank())
                ? UUID.randomUUID().toString().substring(0, 8)
                : id.trim();
        this.fechaCreacion = LocalDateTime.now();
        this.activo = true;
    }

    @Override
    public String getId() {
        return id;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public boolean isActivo() {
        return activo;
    }

    public void desactivar() {
        this.activo = false;
    }

    public void activar() {
        this.activo = true;
    }
}
