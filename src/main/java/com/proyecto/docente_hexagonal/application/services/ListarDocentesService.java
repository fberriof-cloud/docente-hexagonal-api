package com.proyecto.docente_hexagonal.application.services;

import com.proyecto.docente_hexagonal.domain.model.aggregates.Docente;
import com.proyecto.docente_hexagonal.domain.ports.in.ListarDocentesUseCase;
import com.proyecto.docente_hexagonal.domain.ports.out.ListarDocentesPort;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ListarDocentesService implements ListarDocentesUseCase {

    private final ListarDocentesPort listarDocentesPort;

    public ListarDocentesService(ListarDocentesPort listarDocentesPort) {
        this.listarDocentesPort = listarDocentesPort;
    }

    @Override
    public List<Docente> listarDocentes() {
        return listarDocentesPort.listar();
    }
}
