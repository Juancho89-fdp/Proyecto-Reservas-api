package com.unam.poo.reservas.config;

import com.unam.poo.reservas.repository.InMemoryReservaRepository;
import com.unam.poo.reservas.repository.InMemorySalaRepository;
import com.unam.poo.reservas.repository.InMemoryUsuarioRepository;
import com.unam.poo.reservas.repository.ReservaRepository;
import com.unam.poo.reservas.repository.SalaRepository;
import com.unam.poo.reservas.repository.UsuarioRepository;
import com.unam.poo.reservas.service.ReservaService;
import com.unam.poo.reservas.service.SalaService;
import com.unam.poo.reservas.service.UsuarioService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Capa de configuracion: inyecta las implementaciones concretas en las interfaces
 * y desacopla los servicios del mecanismo de persistencia.
 */
@Configuration
public class AppConfig {

    @Bean
    public UsuarioRepository usuarioRepository() {
        return new InMemoryUsuarioRepository();
    }

    @Bean
    public SalaRepository salaRepository() {
        return new InMemorySalaRepository();
    }

    @Bean
    public ReservaRepository reservaRepository() {
        return new InMemoryReservaRepository();
    }

    @Bean
    public UsuarioService usuarioService(UsuarioRepository usuarioRepository) {
        return new UsuarioService(usuarioRepository);
    }

    @Bean
    public SalaService salaService(SalaRepository salaRepository) {
        return new SalaService(salaRepository);
    }

    @Bean
    public ReservaService reservaService(ReservaRepository reservaRepository,
                                         UsuarioService usuarioService,
                                         SalaService salaService) {
        return new ReservaService(reservaRepository, usuarioService, salaService);
    }
}
