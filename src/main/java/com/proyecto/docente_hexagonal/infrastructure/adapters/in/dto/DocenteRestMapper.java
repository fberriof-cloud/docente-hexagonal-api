package com.proyecto.docente_hexagonal.infrastructure.adapters.in.dto;

import com.proyecto.docente_hexagonal.domain.model.aggregates.Docente;

public class DocenteRestMapper {

    // Request DTO -> Dominio
    public static Docente toDomain(DocenteRequest request) {
        if (request == null) {
            return null;
        }

        return new Docente(
            request.getNombre(),
            request.getApellidos(),
            request.getEmail(),
            request.getTelefono(),
            request.getBlog(),
            request.getProfesional(),
            request.getEscalafon(),
            request.getIdioma(),
            request.getAniosExperiencia(),
            request.getAreaTrabajo()
        );
    }

    // Dominio -> Response DTO
    public static DocenteResponse toResponse(Docente docente) {
        if (docente == null) {
            return null;
        }

        DocenteResponse response = new DocenteResponse();

        response.setId(docente.getId());
        response.setNombre(docente.getNombre());
        response.setApellidos(docente.getApellidos());
        response.setEmail(docente.getEmail());
        response.setTelefono(docente.getTelefono());
        response.setBlog(docente.getBlog());
        response.setProfesional(docente.getProfesional());
        response.setEscalafon(docente.getEscalafon());
        response.setIdioma(docente.getIdioma());
        response.setAniosExperiencia(docente.getAniosExperiencia());
        response.setAreaTrabajo(docente.getAreaTrabajo());

        return response;
    }
}
