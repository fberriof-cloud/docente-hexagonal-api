package com.proyecto.docente_hexagonal.domain.model.aggregates;

public class Usuario {

    private Long id;
    private String username;
    private String password;
    private String email;

    public Usuario(Long id, String username, String password, String email) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.email = email;
    }

    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getEmail() { return email; }
}
