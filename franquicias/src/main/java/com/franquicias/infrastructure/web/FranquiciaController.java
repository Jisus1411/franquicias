package com.franquicias.infrastructure.web;

import com.franquicias.application.FranquiciaService;
import com.franquicias.domain.model.Franquicia;
import com.franquicias.domain.model.Producto;
import com.franquicias.domain.model.Sucursal;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class FranquiciaController {

    private final FranquiciaService service;

    public FranquiciaController(FranquiciaService service) {
        this.service = service;
    }

    public record CrearFranquiciaRequest(String nombre) {}
    public record CrearSucursalRequest(String nombre) {}
    public record CrearProductoRequest(String nombre, Integer stock) {}
    public record ActualizarStockRequest(Integer stock) {}

    @PostMapping("/franquicias")
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Franquicia> crearFranquicia(@RequestBody CrearFranquiciaRequest request) {
        return service.crearFranquicia(request.nombre());
    }

    @GetMapping("/franquicias")
    public Flux<Franquicia> listarFranquicias() {
        return service.listarFranquicias();
    }

    @PostMapping("/franquicias/{franquiciaId}/sucursales")
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Sucursal> agregarSucursal(
            @PathVariable Long franquiciaId,
            @RequestBody CrearSucursalRequest request
    ) {
        return service.agregarSucursal(franquiciaId, request.nombre());
    }

    @PostMapping("/sucursales/{sucursalId}/productos")
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Producto> agregarProducto(
            @PathVariable Long sucursalId,
            @RequestBody CrearProductoRequest request
    ) {
        return service.agregarProducto(sucursalId, request.nombre(), request.stock());
    }

    @DeleteMapping("/productos/{productoId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> eliminarProducto(@PathVariable Long productoId) {
        return service.eliminarProducto(productoId);
    }

    @PatchMapping("/productos/{productoId}/stock")
    public Mono<Producto> actualizarStock(
            @PathVariable Long productoId,
            @RequestBody ActualizarStockRequest request
    ) {
        return service.actualizarStock(productoId, request.stock());
    }

    @GetMapping("/franquicias/{franquiciaId}/productos/mayor-stock")
    public Flux<Map<String, Object>> obtenerProductoMayorStock(@PathVariable Long franquiciaId) {
        return service.obtenerProductoMayorStockPorSucursal(franquiciaId);
    }
}
