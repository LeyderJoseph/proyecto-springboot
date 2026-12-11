package com.k4.proyecto_springboot.repository;

import com.k4.proyecto_springboot.model.Bodega;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BodegaRepository extends JpaRepository<Bodega, Long> {
    boolean existsByNombreIgnoreCase(String nombre);
}
