package com.franquicias.infrastructure.persistence.repository;

import com.franquicias.infrastructure.persistence.entity.ProductoEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface R2dbcProductoRepository extends ReactiveCrudRepository<ProductoEntity, Long> {
    Flux<ProductoEntity> findBySucursalId(Long sucursalId);
}
