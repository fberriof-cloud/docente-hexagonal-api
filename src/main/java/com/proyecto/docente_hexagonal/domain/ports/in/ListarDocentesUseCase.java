package com.proyecto.docente_hexagonal.domain.ports.in;

import com.proyecto.docente_hexagonal.domain.model.aggregates.Docente;
import java.util.List;

public interface ListarDocentesUseCase {
    List<Docente> listarDocentes();
}
