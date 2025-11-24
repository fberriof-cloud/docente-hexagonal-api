package com.proyecto.docente_hexagonal.infrastructure.adapters.in;

import com.proyecto.docente_hexagonal.domain.ports.in.*;
import com.proyecto.docente_hexagonal.infrastructure.adapters.in.dto.DocenteRequest;
import com.proyecto.docente_hexagonal.infrastructure.adapters.in.dto.DocenteResponse;
import com.proyecto.docente_hexagonal.infrastructure.adapters.in.dto.DocenteRestMapper;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/docentes")
public class DocenteRestController {

    private final CrearDocenteUseCase crearDocenteUseCase;
    private final ActualizarDocenteUseCase actualizarDocenteUseCase;
    private final EliminarDocenteUseCase eliminarDocenteUseCase;
    private final BuscarDocenteUseCase buscarDocenteUseCase;
    private final ListarDocentesUseCase listarDocentesUseCase;

    public DocenteRestController(
            CrearDocenteUseCase crearDocenteUseCase,
            ActualizarDocenteUseCase actualizarDocenteUseCase,
            EliminarDocenteUseCase eliminarDocenteUseCase,
            BuscarDocenteUseCase buscarDocenteUseCase,
            ListarDocentesUseCase listarDocentesUseCase) {

        this.crearDocenteUseCase = crearDocenteUseCase;
        this.actualizarDocenteUseCase = actualizarDocenteUseCase;
        this.eliminarDocenteUseCase = eliminarDocenteUseCase;
        this.buscarDocenteUseCase = buscarDocenteUseCase;
        this.listarDocentesUseCase = listarDocentesUseCase;
    }

    @PostMapping
    public DocenteResponse crear(@RequestBody DocenteRequest request) {
        return DocenteRestMapper.toResponse(
                crearDocenteUseCase.crearDocente(
                        DocenteRestMapper.toDomain(request)
                )
        );
    }

    @GetMapping
    public List<DocenteResponse> listar() {
        return listarDocentesUseCase.listarDocentes()
                .stream()
                .map(DocenteRestMapper::toResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public DocenteResponse buscar(@PathVariable Long id) {
        return DocenteRestMapper.toResponse(
                buscarDocenteUseCase.buscarDocentePorId(id)
        );
    }

    @PutMapping("/{id}")
    public DocenteResponse actualizar(@PathVariable Long id, @RequestBody DocenteRequest request) {
        return DocenteRestMapper.toResponse(
                actualizarDocenteUseCase.actualizarDocente(
                        id, DocenteRestMapper.toDomain(request)
                )
        );
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        eliminarDocenteUseCase.eliminarDocente(id);
    }
}
