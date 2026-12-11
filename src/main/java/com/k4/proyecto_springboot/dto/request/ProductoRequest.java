package com.k4.proyecto_springboot.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ProductoRequest(
        @NotBlank(message = "El SKU es obligatorio") @Size(max = 50) String sku,
        @NotBlank(message = "El nombre es obligatorio") @Size(max = 120) String nombre,
        @NotBlank(message = "La talla es obligatoria") @Size(max = 50) String talla,
        @NotBlank(message = "El color es obligatorio") @Size(max = 50) String color,
        @NotNull(message = "El precio es obligatorio") @DecimalMin(value = "0.01", message = "El precio debe ser mayor que cero") BigDecimal precio,
        @NotNull(message = "La categoría es obligatoria") Long categoriaId
) {
}
