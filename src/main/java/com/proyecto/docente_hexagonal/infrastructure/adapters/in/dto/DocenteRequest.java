package com.proyecto.docente_hexagonal.infrastructure.adapters.in.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DocenteRequest {

    private String nombre;
    private String apellidos;
    private String email;
    private String telefono;
    private String blog;
    private String profesional;
    private String escalafon;
    private String idioma;
    private int aniosExperiencia;
    private String areaTrabajo;
}
