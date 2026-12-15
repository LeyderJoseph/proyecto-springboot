package com.k4.proyecto_springboot.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Información de una bodega y su encargado")
public record BodegaResponse(Long id, String nombre, String departamento, String ciudad, Integer capacidad,
                             Long encargadoId, String encargadoUsername) {
}
