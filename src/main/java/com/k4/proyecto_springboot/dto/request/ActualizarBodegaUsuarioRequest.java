package com.k4.proyecto_springboot.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Asignación de una bodega a un usuario")
public record ActualizarBodegaUsuarioRequest(
        @Schema(description = "ID de la bodega; nulo para retirar la asignación", example = "1", nullable = true)
        Long bodegaId) { }
