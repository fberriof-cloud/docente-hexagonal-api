package com.proyecto.docente_hexagonal.domain.ports.out;

import com.proyecto.docente_hexagonal.domain.model.aggregates.Docente;

public interface ActualizarDocentePort {
    Docente actualizar(Long id, Docente docente);
}
