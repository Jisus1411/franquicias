package com.franquicias.infrastructure.persistence.adapter;

import com.franquicias.domain.model.Producto;
import com.franquicias.domain.repository.ProductoRepository;
import com.franquicias.infrastructure.persistence.entity.ProductoEntity;
import com.franquicias.infrastructure.persistence.repository.R2dbcProductoRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class ProductoRepositoryAdapter implements ProductoRepository {

    private final R2dbcProductoRepository repository;

    public ProductoRepositoryAdapter(R2dbcProductoRepository repository) {
        this.repository = repository;
    }

    @Override
    public Mono<Producto> guardar(Producto producto) {
        ProductoEntity entity = new ProductoEntity(
                producto.getId(),
                producto.getNombre(),
                producto.getStock(),
                producto.getSucursalId()
        );
        return repository.save(entity)
                .map(saved -> new Producto(saved.getId(), saved.getNombre(), saved.getStock(), saved.getSucursalId()));
    }

    @Override
    public Mono<Producto> buscarPorId(Long id) {
        return repository.findById(id)
                .map(e -> new Producto(e.getId(), e.getNombre(), e.getStock(), e.getSucursalId()));
    }

    @Override
    public Flux<Producto> buscarPorSucursalId(Long sucursalId) {
        return repository.findBySucursalId(sucursalId)
                .map(e -> new Producto(e.getId(), e.getNombre(), e.getStock(), e.getSucursalId()));
    }

    @Override
    public Mono<Void> eliminarPorId(Long id) {
        return repository.deleteById(id);
    }
}
