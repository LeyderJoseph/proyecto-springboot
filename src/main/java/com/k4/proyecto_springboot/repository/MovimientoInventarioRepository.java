package com.k4.proyecto_springboot.repository;

import com.k4.proyecto_springboot.model.MovimientoInventario;
import com.k4.proyecto_springboot.model.TipoMovimiento;
import com.k4.proyecto_springboot.dto.response.ProductoMasMovidoResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface MovimientoInventarioRepository extends JpaRepository<MovimientoInventario, Long> {
    List<MovimientoInventario> findAllByOrderByFechaDesc();

    @Query("""
            select m from MovimientoInventario m
            where (:tipo is null or m.tipo = :tipo)
              and (:productoId is null or m.producto.id = :productoId)
              and (:bodegaId is null or m.bodegaOrigen.id = :bodegaId or m.bodegaDestino.id = :bodegaId)
              and (:usuario is null or lower(m.usuario.username) like lower(concat('%', :usuario, '%')))
              and (:desde is null or m.fecha >= :desde)
              and (:hasta is null or m.fecha <= :hasta)
            order by m.fecha desc
            """)
    List<MovimientoInventario> buscarParaAuditoria(
            @Param("tipo") TipoMovimiento tipo,
            @Param("productoId") Long productoId,
            @Param("bodegaId") Long bodegaId,
            @Param("usuario") String usuario,
            @Param("desde") LocalDateTime desde,
            @Param("hasta") LocalDateTime hasta);

    @Query("""
            select new com.k4.proyecto_springboot.dto.response.ProductoMasMovidoResponse(
                m.producto.id, m.producto.sku, m.producto.nombre, count(m.id), sum(m.cantidad))
            from MovimientoInventario m
            where (:desde is null or m.fecha >= :desde)
              and (:hasta is null or m.fecha <= :hasta)
            group by m.producto.id, m.producto.sku, m.producto.nombre
            order by sum(m.cantidad) desc, count(m.id) desc, m.producto.nombre
            """)
    List<ProductoMasMovidoResponse> productosMasMovidos(@Param("desde") LocalDateTime desde,
                                                         @Param("hasta") LocalDateTime hasta);
}
