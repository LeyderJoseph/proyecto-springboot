package com.k4.proyecto_springboot.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

@Schema(description = "Producto de calzado registrado")
public record ProductoResponse(Long id, String sku, String nombre, String talla, String color,
                               BigDecimal precio, Long categoriaId, String categoriaNombre) {
}
