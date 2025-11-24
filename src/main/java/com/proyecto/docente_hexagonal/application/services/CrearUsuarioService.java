package com.proyecto.docente_hexagonal.application.services;

import org.springframework.stereotype.Service;

import com.proyecto.docente_hexagonal.domain.model.aggregates.Usuario;
import com.proyecto.docente_hexagonal.domain.ports.in.CrearUsuarioUseCase;
import com.proyecto.docente_hexagonal.domain.ports.out.UsuarioRepositoryPort;

@Service
public class CrearUsuarioService implements CrearUsuarioUseCase {

    private final UsuarioRepositoryPort usuarioRepository;

    public CrearUsuarioService(UsuarioRepositoryPort usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public Usuario crearUsuario(Usuario usuario) {
        return usuarioRepository.guardar(usuario);
    }
}
