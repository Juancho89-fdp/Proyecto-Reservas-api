package com.unam.poo.reservas.domain;

public enum RolUsuario {
    ESTUDIANTE(2),
    PROFESOR(5),
    ADMINISTRADOR(10);

    private final int limiteReservasActivas;

    RolUsuario(int limiteReservasActivas) {
        this.limiteReservasActivas = limiteReservasActivas;
    }

    public int getLimiteReservasActivas() {
        return limiteReservasActivas;
    }
}
