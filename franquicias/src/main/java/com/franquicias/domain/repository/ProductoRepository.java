package com.franquicias.domain.repository;

import com.franquicias.domain.model.Producto;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductoRepository {
    Mono<Producto> guardar(Producto producto);
    Mono<Producto> buscarPorId(Long id);
    Flux<Producto> buscarPorSucursalId(Long sucursalId);
    Mono<Void> eliminarPorId(Long id);
}
