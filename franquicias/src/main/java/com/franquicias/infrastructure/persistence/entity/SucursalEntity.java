package com.franquicias.infrastructure.persistence.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table("sucursales")
public class SucursalEntity {
    @Id
    private Long id;
    private String nombre;
    private Long franquiciaId;
}
