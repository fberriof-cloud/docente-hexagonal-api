package com.proyecto.docente_hexagonal.infrastructure.adapters.out;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "usuarios")
@Getter
@Setter
public class UsuarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String password;
    private String email;

    public UsuarioEntity() {
    }

    public UsuarioEntity(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
    }
}
