package com.proyecto.docente_hexagonal.domain.model.aggregates;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Docente {

    private Long id;
    private String nombre;
    private String apellidos;
    private String email;
    private String telefono;
    private String blog;
    private String profesional;
    private String escalafon;
    private String idioma;
    private Integer aniosExperiencia;
    private String areaTrabajo;

    // Constructor vacío (necesario para frameworks / mappers)
    public Docente() {
    }

    // Constructor sin id (para crear nuevos docentes)
    public Docente(String nombre,
                   String apellidos,
                   String email,
                   String telefono,
                   String blog,
                   String profesional,
                   String escalafon,
                   String idioma,
                   Integer aniosExperiencia,
                   String areaTrabajo) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.email = email;
        this.telefono = telefono;
        this.blog = blog;
        this.profesional = profesional;
        this.escalafon = escalafon;
        this.idioma = idioma;
        this.aniosExperiencia = aniosExperiencia;
        this.areaTrabajo = areaTrabajo;
    }

    // Constructor con id (para leer / actualizar docentes existentes)
    public Docente(Long id,
                   String nombre,
                   String apellidos,
                   String email,
                   String telefono,
                   String blog,
                   String profesional,
                   String escalafon,
                   String idioma,
                   Integer aniosExperiencia,
                   String areaTrabajo) {
        this(nombre, apellidos, email, telefono, blog, profesional, escalafon,
             idioma, aniosExperiencia, areaTrabajo);
        this.id = id;
    }
}
