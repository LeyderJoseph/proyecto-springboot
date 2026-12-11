package com.k4.proyecto_springboot.repository;

import com.k4.proyecto_springboot.model.InventarioBodega;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.repository.query.Param;

import jakarta.persistence.LockModeType;
import java.util.List;
import java.util.Optional;

public interface InventarioBodegaRepository extends JpaRepository<InventarioBodega, Long> {
    List<InventarioBodega> findAllByBodegaId(Long bodegaId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<InventarioBodega> findByBodegaIdAndProductoId(@Param("bodegaId") Long bodegaId, @Param("productoId") Long productoId);
}
