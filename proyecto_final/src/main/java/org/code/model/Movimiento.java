package org.code.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.code.model.enums.TipoMovimiento;

import java.time.LocalDateTime;

import static jakarta.persistence.FetchType.LAZY;

@Entity
@Table(name = "movimientos")
@Setter @Getter
@NoArgsConstructor @AllArgsConstructor
public class Movimiento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime fecha;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TipoMovimiento tipo;
    @ManyToOne(fetch = LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;
    @ManyToOne(fetch = LAZY)
    @JoinColumn(name = "bodega_origen_id")
    private Bodega bodegaOrigen;
    @ManyToOne(fetch = LAZY)
    @JoinColumn(name = "bodega_destino_id")
    private Bodega bodegaDestino;

}
