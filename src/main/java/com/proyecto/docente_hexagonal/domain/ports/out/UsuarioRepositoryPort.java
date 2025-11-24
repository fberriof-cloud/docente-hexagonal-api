package com.proyecto.docente_hexagonal.domain.ports.out;

import com.proyecto.docente_hexagonal.domain.model.aggregates.Usuario;

public interface UsuarioRepositoryPort {
    Usuario guardar(Usuario usuario);
    Usuario buscarPorUsername(String username);
}
