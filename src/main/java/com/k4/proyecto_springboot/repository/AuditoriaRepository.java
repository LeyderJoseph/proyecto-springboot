package com.k4.proyecto_springboot.repository;

import com.k4.proyecto_springboot.model.Auditoria;
import com.k4.proyecto_springboot.model.TipoOperacionAuditoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface AuditoriaRepository extends JpaRepository<Auditoria, Long> {
    @Query("""
            select a from Auditoria a
            where (:operacion is null or a.operacion = :operacion)
              and (:entidad is null or lower(a.entidad) = lower(:entidad))
              and (:usuario is null or lower(a.usuarioNombre) like lower(concat('%', :usuario, '%')))
              and (:desde is null or a.fecha >= :desde)
              and (:hasta is null or a.fecha <= :hasta)
            order by a.fecha desc
            """)
    List<Auditoria> buscar(@Param("operacion") TipoOperacionAuditoria operacion,
                           @Param("entidad") String entidad,
                           @Param("usuario") String usuario,
                           @Param("desde") LocalDateTime desde,
                           @Param("hasta") LocalDateTime hasta);
}
