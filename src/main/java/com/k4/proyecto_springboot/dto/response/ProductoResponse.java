package com.k4.proyecto_springboot.dto.response;

import java.math.BigDecimal;

public record ProductoResponse(Long id, String sku, String nombre, String talla, String color,
                               BigDecimal precio, Long categoriaId, String categoriaNombre) {
}
