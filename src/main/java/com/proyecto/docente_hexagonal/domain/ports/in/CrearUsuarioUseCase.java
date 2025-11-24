package com.proyecto.docente_hexagonal.domain.ports.in;

import com.proyecto.docente_hexagonal.domain.model.aggregates.Usuario;

public interface CrearUsuarioUseCase {
    Usuario crearUsuario(Usuario usuario);
}
