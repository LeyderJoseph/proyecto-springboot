package com.k4.proyecto_springboot.repository;

import com.k4.proyecto_springboot.model.InventarioBodega;
import com.k4.proyecto_springboot.dto.response.StockBodegaResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;

import jakarta.persistence.LockModeType;
import java.util.List;
import java.util.Optional;

public interface InventarioBodegaRepository extends JpaRepository<InventarioBodega, Long> {
    List<InventarioBodega> findAllByBodegaId(Long bodegaId);

    List<InventarioBodega> findByCantidadLessThan(Integer cantidad);

    @Query("""
            select new com.k4.proyecto_springboot.dto.response.StockBodegaResponse(
                b.id, b.nombre, coalesce(sum(i.cantidad), 0))
            from Bodega b left join InventarioBodega i on i.bodega = b
            group by b.id, b.nombre
            order by b.nombre
            """)
    List<StockBodegaResponse> calcularStockTotalPorBodega();

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<InventarioBodega> findByBodegaIdAndProductoId(@Param("bodegaId") Long bodegaId, @Param("productoId") Long productoId);
}
