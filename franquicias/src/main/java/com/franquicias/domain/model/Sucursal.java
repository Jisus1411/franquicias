package com.franquicias.domain.model;

public class Sucursal {

    private final Long id;
    private final String nombre;
    private final Long franquiciaId;

    public Sucursal(Long id, String nombre, Long franquiciaId) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la sucursal es obligatorio");
        }
        if (franquiciaId == null) {
            throw new IllegalArgumentException("El id de la franquicia es obligatorio");
        }
        this.id = id;
        this.nombre = nombre.trim();
        this.franquiciaId = franquiciaId;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Long getFranquiciaId() {
        return franquiciaId;
    }
}
