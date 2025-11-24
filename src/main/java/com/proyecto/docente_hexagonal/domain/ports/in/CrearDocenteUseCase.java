package com.proyecto.docente_hexagonal.domain.ports.in;

import com.proyecto.docente_hexagonal.domain.model.aggregates.Docente;

public interface CrearDocenteUseCase {
    Docente crearDocente(Docente docente);
}
