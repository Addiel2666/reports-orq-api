package com.bancoppel.report.repository;

import com.bancoppel.report.model.OrquestadorBitacoraSolicitud;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface OrquestadorSolicitudRepository extends JpaRepository<OrquestadorBitacoraSolicitud,Integer> {

    @Query(value = "select count(*) from orquestador_bitacora_solicitud obs where obs.created_at between :inicio AND :fin", nativeQuery = true)
    Integer contadorSolicitudRango(@Param("inicio") LocalDateTime inicio, @Param("fin") LocalDateTime fin);

}
