package com.k4.proyecto_springboot.repository;

import com.k4.proyecto_springboot.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    boolean existsBySkuIgnoreCase(String sku);
    boolean existsByCategoriaId(Long categoriaId);
}
