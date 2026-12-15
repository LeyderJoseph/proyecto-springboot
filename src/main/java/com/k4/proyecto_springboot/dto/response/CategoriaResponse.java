package com.k4.proyecto_springboot.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Categoría registrada")
public record CategoriaResponse(
        @Schema(example = "1") Long id,
        @Schema(example = "Running") String nombre) {
}
