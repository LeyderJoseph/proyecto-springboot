package com.k4.proyecto_springboot.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "auditorias")
@Getter
@Setter
@NoArgsConstructor
public class Auditoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private TipoOperacionAuditoria operacion;

    @Column(nullable = false, length = 80)
    private String entidad;

    @Column(nullable = false)
    private Long entidadId;

    @Column(nullable = false)
    private LocalDateTime fecha = LocalDateTime.now();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @Column(nullable = false, length = 60)
    private String usuarioNombre;

    @Lob
    @Column(name = "valor_anterior", columnDefinition = "TEXT")
    private String valorAnterior;

    @Lob
    @Column(name = "valor_nuevo", columnDefinition = "TEXT")
    private String valorNuevo;
}
