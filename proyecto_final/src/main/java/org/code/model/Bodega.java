package org.code.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "bodegas")
@Setter @Getter
@NoArgsConstructor @AllArgsConstructor
public class Bodega {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;
    @Column(nullable = false, length = 150)
    private String ubicacion;
    @Column(nullable = false, name = "capacidad")
    private Integer capacidad;
    @Column(nullable = false, name = "encargado", length = 100)
    private String encargado;
}
