package com.proyecto.docente_hexagonal.domain.ports.out;

import com.proyecto.docente_hexagonal.domain.model.aggregates.Docente;

public interface GuardarDocentePort {
    Docente guardar(Docente docente);
}
