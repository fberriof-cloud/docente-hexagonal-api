package com.proyecto.docente_hexagonal.domain.model.valueobjects;

public class Telefono {

    private final String value;

    public Telefono(String value) {
        if (value == null || value.length() < 7) {
            throw new IllegalArgumentException("Teléfono inválido");
        }
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
