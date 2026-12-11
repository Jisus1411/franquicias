package com.franquicias.domain.repository;

import com.franquicias.domain.model.Sucursal;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface SucursalRepository {
    Mono<Sucursal> guardar(Sucursal sucursal);
    Mono<Sucursal> buscarPorId(Long id);
    Flux<Sucursal> buscarPorFranquiciaId(Long franquiciaId);
}
