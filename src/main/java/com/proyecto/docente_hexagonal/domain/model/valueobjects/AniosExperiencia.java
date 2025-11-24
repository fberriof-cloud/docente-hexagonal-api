package com.proyecto.docente_hexagonal.domain.model.valueobjects;

public class AniosExperiencia {

    private final int value;

    public AniosExperiencia(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("Años de experiencia no puede ser negativo");
        }
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
