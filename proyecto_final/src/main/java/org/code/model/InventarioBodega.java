package org.code.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import static jakarta.persistence.FetchType.LAZY;

@Entity
@Table(name = "inventario_bodega", uniqueConstraints = @UniqueConstraint(columnNames = {"bodega_id", "producto_id"}))
@Setter @Getter
@NoArgsConstructor @AllArgsConstructor
public class InventarioBodega {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = LAZY)
    @JoinColumn(name = "bodega_id", nullable = false)
    private Bodega bodega;
    @ManyToOne(fetch = LAZY)
    @JoinColumn(name = "producto_id", nullable = false)
    private Producto producto;
    @Column(nullable = false, name = "cantidad")
    private Integer cantidad;

}
