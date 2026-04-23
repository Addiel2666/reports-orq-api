package com.bancoppel.report.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data // Genera Getters, Setters, etc. (Lombok)
@Entity
@Table(name = "orquestador_bitacora_solicitud", schema = "public")
@AllArgsConstructor
@NoArgsConstructor
public class OrquestadorBitacoraSolicitud {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idsolicitud")
    private Integer idSolicitud;

    @Column(name = "numsolicitud", length = 50)
    private String numSolicitud;

    @Column(name = "numcliente", length = 50)
    private String numCliente;

    @Column(name = "telefono", length = 20)
    private String telefono;

    @Column(name = "telcifrado", length = 255)
    private String telCifrado;

    @Column(name = "jsonsolicitud", columnDefinition = "TEXT")
    private String jsonSolicitud;

    // Relación con CatEstatus
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idestatus", foreignKey = @ForeignKey(name = "fk_solicitud_estatus"))
    private CatEstatus estatus;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

}