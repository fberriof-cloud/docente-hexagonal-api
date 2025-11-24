package com.proyecto.docente_hexagonal.infrastructure.adapters.out;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DocenteRepository extends JpaRepository<DocenteEntity, Long> {
}
