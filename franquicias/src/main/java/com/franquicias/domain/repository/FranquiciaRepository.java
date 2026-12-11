package com.franquicias.domain.repository;

import com.franquicias.domain.model.Franquicia;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface FranquiciaRepository {
    Mono<Franquicia> guardar(Franquicia franquicia);
    Mono<Franquicia> buscarPorId(Long id);
    Flux<Franquicia> listarTodas();
}
