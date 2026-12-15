package com.k4.proyecto_springboot.dto.response;

public record BodegaResponse(Long id, String nombre, String departamento, String ciudad, Integer capacidad,
                             Long encargadoId, String encargadoUsername) {
}
