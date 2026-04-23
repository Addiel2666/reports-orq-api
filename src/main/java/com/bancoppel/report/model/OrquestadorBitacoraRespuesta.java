package com.bancoppel.report.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data // Genera Getters, Setters, etc. (Lombok)
@Entity
@Table(name = "orquestador_bitacora_respuesta", schema = "public")
@AllArgsConstructor
@NoArgsConstructor
public class OrquestadorBitacoraRespuesta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idrespuesta")
    private Integer idRespuesta;

    // Relación con la Solicitud (FK)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idsolicitud", foreignKey = @ForeignKey(name = "fk_respuesta_solicitud"))
    private OrquestadorBitacoraSolicitud solicitud;

    // Relación con el Proveedor (FK)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idproveedor", foreignKey = @ForeignKey(name = "fk_respuesta_proveedor"))
    private Proveedor proveedor;

    @Column(name = "numcliente", length = 50)
    private String numCliente;

    @Column(name = "telefono", length = 20)
    private String telefono;

    @Column(name = "telcifrado", length = 255)
    private String telCifrado;

    @Column(name = "jsonrespuesta", columnDefinition = "TEXT")
    private String jsonRespuesta;

    @Column(name = "codigoestatus", length = 20)
    private String codigoEstatus;

    @Column(name = "flagconsultasatisfactoria")
    private Boolean flagConsultaSatisfactoria;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

}