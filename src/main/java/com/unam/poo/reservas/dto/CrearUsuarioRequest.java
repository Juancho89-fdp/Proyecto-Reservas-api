package com.unam.poo.reservas.dto;

import com.unam.poo.reservas.domain.RolUsuario;

public record CrearUsuarioRequest(
        String nombre,
        String correo,
        String matricula,
        RolUsuario rol
) {}
