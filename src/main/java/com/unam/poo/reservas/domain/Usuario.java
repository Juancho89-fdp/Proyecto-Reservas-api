package com.unam.poo.reservas.domain;

import com.unam.poo.reservas.exception.ReglaNegocioException;

public class Usuario extends EntidadBase {

    private String nombre;
    private String correo;
    private String matricula;
    private RolUsuario rol;
    private int reservasActivas;

    public Usuario(String id, String nombre, String correo, String matricula, RolUsuario rol) {
        super(id);
        this.nombre = nombre;
        this.correo = correo;
        this.matricula = matricula;
        this.rol = (rol != null) ? rol : RolUsuario.ESTUDIANTE;
        this.reservasActivas = 0;
        validar();
    }

    public Usuario(String nombre, String correo, String matricula, RolUsuario rol) {
        this(null, nombre, correo, matricula, rol);
    }

    @Override
    public void validar() {
        if (nombre == null || nombre.isBlank()) {
            throw new ReglaNegocioException("El nombre del usuario es obligatorio.");
        }
        if (correo == null || !correo.contains("@")) {
            throw new ReglaNegocioException("El correo electronico no tiene un formato valido.");
        }
        if (matricula == null || matricula.isBlank()) {
            throw new ReglaNegocioException("La matricula o numero de cuenta es obligatoria.");
        }
    }

    public boolean puedeReservar() {
        return isActivo() && reservasActivas < rol.getLimiteReservasActivas();
    }

    public void registrarNuevaReserva() {
        if (!isActivo()) {
            throw new ReglaNegocioException("El usuario se encuentra inactivo y no puede reservar.");
        }
        if (!puedeReservar()) {
            throw new ReglaNegocioException(
                    "El usuario alcanzo su limite maximo de " + rol.getLimiteReservasActivas() + " reservas activas."
            );
        }
        this.reservasActivas++;
    }

    public void liberarReserva() {
        if (this.reservasActivas > 0) {
            this.reservasActivas--;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
        validar();
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
        validar();
    }

    public String getMatricula() {
        return matricula;
    }

    public RolUsuario getRol() {
        return rol;
    }

    public int getReservasActivas() {
        return reservasActivas;
    }
}
