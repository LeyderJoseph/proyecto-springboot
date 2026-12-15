package com.k4.proyecto_springboot.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record BodegaRequest(
        @NotBlank(message = "El nombre es obligatorio") @Size(max = 100) String nombre,
        @NotBlank(message = "El departamento es obligatorio") @Size(max = 80) String departamento,
        @NotBlank(message = "La ciudad es obligatoria") @Size(max = 80) String ciudad,
        @NotNull(message = "La capacidad es obligatoria") @Positive(message = "La capacidad debe ser mayor que cero") Integer capacidad,
        Long encargadoId
) {
}
