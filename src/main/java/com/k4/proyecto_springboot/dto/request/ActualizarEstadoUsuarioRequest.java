package com.k4.proyecto_springboot.dto.request;

import com.k4.proyecto_springboot.model.EstadoUsuario;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Nuevo estado para un usuario")
public record ActualizarEstadoUsuarioRequest(
        @Schema(description = "Estado asignado", example = "ACTIVO")
        @NotNull EstadoUsuario estado) {}
