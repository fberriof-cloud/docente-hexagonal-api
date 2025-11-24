package com.proyecto.docente_hexagonal.infrastructure.adapters.out;

import com.proyecto.docente_hexagonal.domain.model.aggregates.Docente;
import com.proyecto.docente_hexagonal.domain.ports.out.*;
import com.proyecto.docente_hexagonal.infrastructure.mapper.DocenteMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class DocentePersistenceAdapter implements
        GuardarDocentePort,
        ActualizarDocentePort,
        EliminarDocentePort,
        BuscarDocentePort,
        ListarDocentesPort {

    private final DocenteRepository docenteRepository;

    public DocentePersistenceAdapter(DocenteRepository docenteRepository) {
        this.docenteRepository = docenteRepository;
    }

    @SuppressWarnings("null")
	@Override
public Docente guardar(Docente docente) {
    DocenteEntity entity = DocenteMapper.toEntity(docente);
    DocenteEntity saved = docenteRepository.save(entity);
    return DocenteMapper.toDomain(saved);
}

   @Override
public Docente actualizar(Long id, Docente docente) {

    // 1. Buscar el docente existente
    DocenteEntity docenteEntity = docenteRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Docente no encontrado con id: " + id));

    // 2. Actualizar los campos con la info del dominio
    docenteEntity.setNombre(docente.getNombre());
    docenteEntity.setApellidos(docente.getApellidos());
    docenteEntity.setEmail(docente.getEmail());
    docenteEntity.setTelefono(docente.getTelefono());
    docenteEntity.setBlog(docente.getBlog());
    docenteEntity.setProfesional(docente.getProfesional());
    docenteEntity.setEscalafon(docente.getEscalafon());
    docenteEntity.setIdioma(docente.getIdioma());
    docenteEntity.setAniosExperiencia(docente.getAniosExperiencia());
    docenteEntity.setAreaTrabajo(docente.getAreaTrabajo());

    // 3. Guardar cambios
    DocenteEntity updated = docenteRepository.save(docenteEntity);

    // 4. Volver al modelo de dominio
    return DocenteMapper.toDomain(updated);
}


    @SuppressWarnings("null")
	@Override
    public void eliminar(Long id) {
        docenteRepository.deleteById(id);
    }

    @SuppressWarnings("null")
	@Override
    public Docente buscarPorId(Long id) {
        return docenteRepository.findById(id)
                .map(DocenteMapper::toDomain)
                .orElse(null);
    }

    @Override
    public List<Docente> listar() {
        return docenteRepository.findAll()
                .stream()
                .map(DocenteMapper::toDomain)
                .collect(Collectors.toList());
    }
}
