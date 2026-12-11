package com.franquicias.infrastructure.persistence.adapter;

import com.franquicias.domain.model.Franquicia;
import com.franquicias.domain.repository.FranquiciaRepository;
import com.franquicias.infrastructure.persistence.entity.FranquiciaEntity;
import com.franquicias.infrastructure.persistence.repository.R2dbcFranquiciaRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class FranquiciaRepositoryAdapter implements FranquiciaRepository {

    private final R2dbcFranquiciaRepository repository;

    public FranquiciaRepositoryAdapter(R2dbcFranquiciaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Mono<Franquicia> guardar(Franquicia franquicia) {
        FranquiciaEntity entity = new FranquiciaEntity(franquicia.getId(), franquicia.getNombre());
        return repository.save(entity)
                .map(saved -> new Franquicia(saved.getId(), saved.getNombre()));
    }

    @Override
    public Mono<Franquicia> buscarPorId(Long id) {
        return repository.findById(id)
                .map(e -> new Franquicia(e.getId(), e.getNombre()));
    }

    @Override
    public Flux<Franquicia> listarTodas() {
        return repository.findAll()
                .map(e -> new Franquicia(e.getId(), e.getNombre()));
    }
}
