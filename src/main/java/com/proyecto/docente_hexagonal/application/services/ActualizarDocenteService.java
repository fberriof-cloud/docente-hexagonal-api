package com.proyecto.docente_hexagonal.application.services;

import com.proyecto.docente_hexagonal.domain.model.aggregates.Docente;
import com.proyecto.docente_hexagonal.domain.ports.in.ActualizarDocenteUseCase;
import com.proyecto.docente_hexagonal.domain.ports.out.ActualizarDocentePort;
import org.springframework.stereotype.Service;

@Service
public class ActualizarDocenteService implements ActualizarDocenteUseCase {

    private final ActualizarDocentePort actualizarDocentePort;

    public ActualizarDocenteService(ActualizarDocentePort actualizarDocentePort) {
        this.actualizarDocentePort = actualizarDocentePort;
    }

    @Override
    public Docente actualizarDocente(Long id, Docente docente) {
        return actualizarDocentePort.actualizar(id, docente);
    }
}
