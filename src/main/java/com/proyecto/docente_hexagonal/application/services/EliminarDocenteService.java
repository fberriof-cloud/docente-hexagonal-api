package com.proyecto.docente_hexagonal.application.services;

import org.springframework.stereotype.Service;

import com.proyecto.docente_hexagonal.domain.ports.in.EliminarDocenteUseCase;
import com.proyecto.docente_hexagonal.domain.ports.out.EliminarDocentePort;

@Service
public class EliminarDocenteService implements EliminarDocenteUseCase {


    private final EliminarDocentePort eliminarDocentePort;

    public EliminarDocenteService(EliminarDocentePort eliminarDocentePort) {
        this.eliminarDocentePort = eliminarDocentePort;
    }

    @Override
    public void eliminarDocente(Long id) {
        eliminarDocentePort.eliminar(id);
    }
}
