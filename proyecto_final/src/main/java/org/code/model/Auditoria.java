package org.code.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.code.model.enums.TipoOperacion;

import java.time.LocalDateTime;

@Entity
@Table(name = "auditorias")
@Setter @Getter
@NoArgsConstructor @AllArgsConstructor
public class Auditoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_operacion", nullable = false)
    private TipoOperacion tipoOperacion;
    @Column(nullable = false, name = "fecha_hora")
    private LocalDateTime fechaHora;
    @Column(nullable = false, length = 50)
    private String usuario;
    @Column(nullable = false, length = 50)
    private String entidad;
    @Column(name = "entidad_id")
    private Long entidadId;
    @Column(name = "valores_anteriores", columnDefinition = "TEXT")
    private String valoresAnteriores;
    @Column(name = "valores_nuevos", columnDefinition = "TEXT")
    private String valoresNuevos;

}
