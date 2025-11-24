package com.proyecto.docente_hexagonal.application.services;

import org.springframework.stereotype.Service;

import com.proyecto.docente_hexagonal.domain.model.aggregates.Docente;
import com.proyecto.docente_hexagonal.domain.ports.in.CrearDocenteUseCase;
import com.proyecto.docente_hexagonal.domain.ports.out.GuardarDocentePort;

@Service
public class CrearDocenteService implements CrearDocenteUseCase {

    private final GuardarDocentePort guardarDocentePort;

    public CrearDocenteService(GuardarDocentePort guardarDocentePort) {
        this.guardarDocentePort = guardarDocentePort;
    }

    @Override
    public Docente crearDocente(Docente docente) {
        return guardarDocentePort.guardar(docente);
    }
}
