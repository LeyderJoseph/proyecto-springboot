package com.k4.proyecto_springboot.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Datos para crear o actualizar una bodega")
public record BodegaRequest(
        @Schema(description = "Nombre único de la bodega", example = "Bodega Central Bogotá")
        @NotBlank(message = "El nombre es obligatorio") @Size(max = 100) String nombre,
        @Schema(description = "Departamento donde se ubica", example = "Cundinamarca")
        @NotBlank(message = "El departamento es obligatorio") @Size(max = 80) String departamento,
        @Schema(description = "Ciudad donde se ubica", example = "Bogotá")
        @NotBlank(message = "La ciudad es obligatoria") @Size(max = 80) String ciudad,
        @Schema(description = "Capacidad máxima de unidades", example = "500")
        @NotNull(message = "La capacidad es obligatoria") @Positive(message = "La capacidad debe ser mayor que cero") Integer capacidad,
        @Schema(description = "ID del empleado encargado; puede ser nulo", example = "2", nullable = true)
        Long encargadoId
) {
}
