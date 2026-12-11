package com.franquicias.domain.model;

public class Franquicia {

    private final Long id;
    private final String nombre;

    public Franquicia(Long id, String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la franquicia es obligatorio");
        }
        this.id = id;
        this.nombre = nombre.trim();
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }
}
