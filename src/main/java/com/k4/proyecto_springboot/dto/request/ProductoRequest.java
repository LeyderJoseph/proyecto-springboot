package com.k4.proyecto_springboot.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(description = "Datos para crear o actualizar un producto de calzado")
public record ProductoRequest(
        @Schema(description = "Código único del producto", example = "ZAP-RUN-002")
        @NotBlank(message = "El SKU es obligatorio") @Size(max = 50) String sku,
        @Schema(description = "Nombre comercial del producto", example = "Zapatilla Runner Pro")
        @NotBlank(message = "El nombre es obligatorio") @Size(max = 120) String nombre,
        @Schema(description = "Talla del calzado", example = "40")
        @NotBlank(message = "La talla es obligatoria") @Size(max = 50) String talla,
        @Schema(description = "Color principal", example = "Negro")
        @NotBlank(message = "El color es obligatorio") @Size(max = 50) String color,
        @Schema(description = "Precio de venta", example = "249900.00")
        @NotNull(message = "El precio es obligatorio") @DecimalMin(value = "0.01", message = "El precio debe ser mayor que cero") BigDecimal precio,
        @Schema(description = "Identificador de la categoría", example = "1")
        @NotNull(message = "La categoría es obligatoria") Long categoriaId
) {
}
