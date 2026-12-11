package com.franquicias.infrastructure.persistence.adapter;

import com.franquicias.domain.model.Sucursal;
import com.franquicias.domain.repository.SucursalRepository;
import com.franquicias.infrastructure.persistence.entity.SucursalEntity;
import com.franquicias.infrastructure.persistence.repository.R2dbcSucursalRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class SucursalRepositoryAdapter implements SucursalRepository {

    private final R2dbcSucursalRepository repository;

    public SucursalRepositoryAdapter(R2dbcSucursalRepository repository) {
        this.repository = repository;
    }

    @Override
    public Mono<Sucursal> guardar(Sucursal sucursal) {
        SucursalEntity entity = new SucursalEntity(sucursal.getId(), sucursal.getNombre(), sucursal.getFranquiciaId());
        return repository.save(entity)
                .map(saved -> new Sucursal(saved.getId(), saved.getNombre(), saved.getFranquiciaId()));
    }

    @Override
    public Mono<Sucursal> buscarPorId(Long id) {
        return repository.findById(id)
                .map(e -> new Sucursal(e.getId(), e.getNombre(), e.getFranquiciaId()));
    }

    @Override
    public Flux<Sucursal> buscarPorFranquiciaId(Long franquiciaId) {
        return repository.findByFranquiciaId(franquiciaId)
                .map(e -> new Sucursal(e.getId(), e.getNombre(), e.getFranquiciaId()));
    }
}
