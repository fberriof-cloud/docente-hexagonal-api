package com.proyecto.docente_hexagonal.application.services;

import org.springframework.stereotype.Service;

import com.proyecto.docente_hexagonal.domain.model.aggregates.Docente;
import com.proyecto.docente_hexagonal.domain.ports.in.BuscarDocenteUseCase;
import com.proyecto.docente_hexagonal.domain.ports.out.BuscarDocentePort;

@Service
public class BuscarDocenteService implements BuscarDocenteUseCase {


    private final BuscarDocentePort buscarDocentePort;

    public BuscarDocenteService(BuscarDocentePort buscarDocentePort) {
        this.buscarDocentePort = buscarDocentePort;
    }

    @Override
    public Docente buscarDocentePorId(Long id) {
        return buscarDocentePort.buscarPorId(id);
    }
}
