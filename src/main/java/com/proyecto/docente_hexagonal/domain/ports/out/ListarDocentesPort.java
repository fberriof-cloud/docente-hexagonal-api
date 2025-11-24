package com.proyecto.docente_hexagonal.domain.ports.out;

import com.proyecto.docente_hexagonal.domain.model.aggregates.Docente;
import java.util.List;

public interface ListarDocentesPort {
    List<Docente> listar();
}
