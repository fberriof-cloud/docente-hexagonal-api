package com.proyecto.docente_hexagonal.infrastructure.adapters.out;

import com.proyecto.docente_hexagonal.domain.model.aggregates.Usuario;
import com.proyecto.docente_hexagonal.domain.ports.out.UsuarioRepositoryPort;
import org.springframework.stereotype.Component;

@Component
public class UsuarioPersistenceAdapter implements UsuarioRepositoryPort {

    private final JpaUsuarioRepository repository;

    public UsuarioPersistenceAdapter(JpaUsuarioRepository repository) {
        this.repository = repository;
    }

    @Override
    public Usuario guardar(Usuario usuario) {
        UsuarioEntity entity = new UsuarioEntity();
        entity.setUsername(usuario.getUsername());
        entity.setPassword(usuario.getPassword());
        entity.setEmail(usuario.getEmail());

        UsuarioEntity saved = repository.save(entity);

        return new Usuario(
                saved.getId(),
                saved.getUsername(),
                saved.getPassword(),
                saved.getEmail()
        );
    }

    @Override
    public Usuario buscarPorUsername(String username) {
        UsuarioEntity entity = repository.findByUsername(username);
        if (entity == null) {
            return null;
        }
        return new Usuario(
                entity.getId(),
                entity.getUsername(),
                entity.getPassword(),
                entity.getEmail()
        );
    }
}
