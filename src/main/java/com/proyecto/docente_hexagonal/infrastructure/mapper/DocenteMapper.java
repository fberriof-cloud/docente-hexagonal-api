package com.proyecto.docente_hexagonal.infrastructure.mapper;

import com.proyecto.docente_hexagonal.domain.model.aggregates.Docente;
import com.proyecto.docente_hexagonal.infrastructure.adapters.out.DocenteEntity;

public class DocenteMapper {

    // Dominio -> Entidad JPA
    public static DocenteEntity toEntity(Docente docente) {
        DocenteEntity entity = new DocenteEntity();

        entity.setId(docente.getId());
        entity.setNombre(docente.getNombre());
        entity.setApellidos(docente.getApellidos());
        entity.setEmail(docente.getEmail());
        entity.setTelefono(docente.getTelefono());
        entity.setBlog(docente.getBlog());
        entity.setProfesional(docente.getProfesional());
        entity.setEscalafon(docente.getEscalafon());
        entity.setIdioma(docente.getIdioma());
        entity.setAniosExperiencia(docente.getAniosExperiencia());
        entity.setAreaTrabajo(docente.getAreaTrabajo());

        return entity;
    }

    // Entidad JPA -> Dominio
    public static Docente toDomain(DocenteEntity entity) {
        if (entity == null) {
            return null;
        }

        return new Docente(
            entity.getId(),
            entity.getNombre(),
            entity.getApellidos(),
            entity.getEmail(),
            entity.getTelefono(),
            entity.getBlog(),
            entity.getProfesional(),
            entity.getEscalafon(),
            entity.getIdioma(),
            entity.getAniosExperiencia(),
            entity.getAreaTrabajo()
        );
    }
}
