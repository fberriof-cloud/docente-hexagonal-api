package com.proyecto.docente_hexagonal.application.services;

import com.proyecto.docente_hexagonal.domain.ports.in.LoginUseCase;
import com.proyecto.docente_hexagonal.domain.ports.out.UsuarioRepositoryPort;

import org.springframework.stereotype.Service;

import com.proyecto.docente_hexagonal.domain.model.aggregates.Usuario;

@Service
public class LoginService implements LoginUseCase {

    private final UsuarioRepositoryPort usuarioRepository;

    public LoginService(UsuarioRepositoryPort usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public boolean login(String username, String password) {
        Usuario usuario = usuarioRepository.buscarPorUsername(username);
        return usuario != null && usuario.getPassword().equals(password);
    }
}
