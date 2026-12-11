package com.franquicias.infrastructure.persistence.repository;

import com.franquicias.infrastructure.persistence.entity.FranquiciaEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface R2dbcFranquiciaRepository extends ReactiveCrudRepository<FranquiciaEntity, Long> {
}
