package com.proyecto.docente_hexagonal.infrastructure.adapters.in.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DocenteResponse {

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
}
