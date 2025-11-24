package com.proyecto.docente_hexagonal.application.services;

import com.proyecto.docente_hexagonal.domain.ports.in.RecordarPasswordUseCase;
import com.proyecto.docente_hexagonal.domain.ports.out.UsuarioRepositoryPort;

import org.springframework.stereotype.Service;

import com.proyecto.docente_hexagonal.domain.model.aggregates.Usuario;

@Service
public class RecordarPasswordService implements RecordarPasswordUseCase {

    private final UsuarioRepositoryPort usuarioRepository;

    public RecordarPasswordService(UsuarioRepositoryPort usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public String recordarPassword(String email) {
        // Buscar si el email existe
        // En un sistema real se enviaría correo, aquí simulamos
        return "Se envió un correo de recuperación a: " + email;
    }
}
