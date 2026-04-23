package com.bancoppel.report.repository;

import com.bancoppel.report.model.OrquestadorBitacoraRespuesta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface OrquestadorRespuestaRepository extends JpaRepository<OrquestadorBitacoraRespuesta,Integer> {

    @Query(value = "select count(*) from orquestador_bitacora_respuesta res where res.created_at between :inicio AND :fin", nativeQuery = true)
    Integer contadorRespuestaRango(@Param("inicio") LocalDateTime inicio, @Param("fin") LocalDateTime fin);

    @Query(value = "select count(*) from orquestador_bitacora_respuesta res where res.created_at between :inicio AND :fin and res.codigoestatus = '200'", nativeQuery = true)
    Integer contadorRespuestaRangoCompleto(@Param("inicio") LocalDateTime inicio, @Param("fin") LocalDateTime fin);

}
