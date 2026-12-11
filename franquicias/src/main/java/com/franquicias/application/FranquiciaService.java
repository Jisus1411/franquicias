package com.franquicias.application;

import com.franquicias.domain.model.Franquicia;
import com.franquicias.domain.model.Producto;
import com.franquicias.domain.model.Sucursal;
import com.franquicias.domain.repository.FranquiciaRepository;
import com.franquicias.domain.repository.ProductoRepository;
import com.franquicias.domain.repository.SucursalRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class FranquiciaService {

    private final FranquiciaRepository franquiciaRepository;
    private final SucursalRepository sucursalRepository;
    private final ProductoRepository productoRepository;

    public FranquiciaService(
            FranquiciaRepository franquiciaRepository,
            SucursalRepository sucursalRepository,
            ProductoRepository productoRepository
    ) {
        this.franquiciaRepository = franquiciaRepository;
        this.sucursalRepository = sucursalRepository;
        this.productoRepository = productoRepository;
    }

    public Mono<Franquicia> crearFranquicia(String nombre) {
        return franquiciaRepository.guardar(new Franquicia(null, nombre));
    }

    public Flux<Franquicia> listarFranquicias() {
        return franquiciaRepository.listarTodas();
    }

    public Mono<Sucursal> agregarSucursal(Long franquiciaId, String nombreSucursal) {
        return franquiciaRepository.buscarPorId(franquiciaId)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Franquicia no encontrada")))
                .flatMap(f -> sucursalRepository.guardar(new Sucursal(null, nombreSucursal, f.getId())));
    }

    public Mono<Producto> agregarProducto(Long sucursalId, String nombreProducto, Integer stock) {
        return sucursalRepository.buscarPorId(sucursalId)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Sucursal no encontrada")))
                .flatMap(s -> productoRepository.guardar(new Producto(null, nombreProducto, stock, s.getId())));
    }

    public Mono<Void> eliminarProducto(Long productoId) {
        return productoRepository.buscarPorId(productoId)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Producto no encontrado")))
                .flatMap(p -> productoRepository.eliminarPorId(p.getId()));
    }

    public Mono<Producto> actualizarStock(Long productoId, Integer nuevoStock) {
        return productoRepository.buscarPorId(productoId)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Producto no encontrado")))
                .map(producto -> producto.conStock(nuevoStock))
                .flatMap(productoRepository::guardar);
    }

    public Flux<Map<String, Object>> obtenerProductoMayorStockPorSucursal(Long franquiciaId) {
        return franquiciaRepository.buscarPorId(franquiciaId)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Franquicia no encontrada")))
                .flatMapMany(franquicia -> sucursalRepository.buscarPorFranquiciaId(franquicia.getId())
                        .flatMap(sucursal -> productoRepository.buscarPorSucursalId(sucursal.getId())
                                .filter(p -> p.getStock() > 0)
                                .sort(Comparator.comparing(Producto::getStock).reversed())
                                .next()
                                .map(topProducto -> {
                                    Map<String, Object> item = new LinkedHashMap<>();
                                    item.put("franquicia", franquicia.getNombre());
                                    item.put("sucursalId", sucursal.getId());
                                    item.put("sucursal", sucursal.getNombre());
                                    item.put("productoId", topProducto.getId());
                                    item.put("producto", topProducto.getNombre());
                                    item.put("stock", topProducto.getStock());
                                    return item;
                                })
                                .switchIfEmpty(Mono.fromSupplier(() -> {
                                    Map<String, Object> item = new LinkedHashMap<>();
                                    item.put("franquicia", franquicia.getNombre());
                                    item.put("sucursalId", sucursal.getId());
                                    item.put("sucursal", sucursal.getNombre());
                                    item.put("estado", "existencias agotadas");
                                    return item;
                                }))
                        )
                );
    }
}
