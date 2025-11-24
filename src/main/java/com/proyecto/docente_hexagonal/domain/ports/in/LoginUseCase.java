package com.proyecto.docente_hexagonal.domain.ports.in;

public interface LoginUseCase {
    boolean login(String username, String password);
}
