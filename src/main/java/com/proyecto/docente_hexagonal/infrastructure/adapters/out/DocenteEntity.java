package com.proyecto.docente_hexagonal.infrastructure.adapters.out;

import com.proyecto.docente_hexagonal.domain.model.valueobjects.Email;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "docentes")
@Getter
@Setter
public class DocenteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

   // Ejemplo de los campos en DocenteEntity
private String nombre;
private String apellidos;
private String email;
private String telefono;
private String blog;
private String profesional;
private String escalafon;
private String idioma;

    @Column(name = "anios_experiencia") // nombre de la columna en BD
    private Integer aniosExperiencia;

    @Column(name = "area_trabajo")
    private String areaTrabajo;
}
