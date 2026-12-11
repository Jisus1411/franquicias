package com.franquicias.domain.model;

public class Producto {

    private final Long id;
    private final String nombre;
    private final Integer stock;
    private final Long sucursalId;

    public Producto(Long id, String nombre, Integer stock, Long sucursalId) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del producto es obligatorio");
        }
        if (stock == null || stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser nulo ni negativo");
        }
        if (sucursalId == null) {
            throw new IllegalArgumentException("El id de la sucursal es obligatorio");
        }
        this.id = id;
        this.nombre = nombre.trim();
        this.stock = stock;
        this.sucursalId = sucursalId;
    }

    public Producto conStock(Integer nuevoStock) {
        return new Producto(this.id, this.nombre, nuevoStock, this.sucursalId);
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Integer getStock() {
        return stock;
    }

    public Long getSucursalId() {
        return sucursalId;
    }
}
