package com.proyecto.docente_hexagonal.application;

import com.proyecto.docente_hexagonal.application.services.*;
import com.proyecto.docente_hexagonal.domain.ports.out.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    @Bean
    public CrearDocenteService crearDocenteService(GuardarDocentePort guardarDocentePort) {
        return new CrearDocenteService(guardarDocentePort);
    }

    @Bean
    public ActualizarDocenteService actualizarDocenteService(ActualizarDocentePort actualizarDocentePort) {
        return new ActualizarDocenteService(actualizarDocentePort);
    }

    @Bean
    public EliminarDocenteService eliminarDocenteService(EliminarDocentePort eliminarDocentePort) {
        return new EliminarDocenteService(eliminarDocentePort);
    }

    @Bean
    public BuscarDocenteService buscarDocenteService(BuscarDocentePort buscarDocentePort) {
        return new BuscarDocenteService(buscarDocentePort);
    }

    @Bean
    public ListarDocentesService listarDocentesService(ListarDocentesPort listarDocentesPort) {
        return new ListarDocentesService(listarDocentesPort);
    }
}
