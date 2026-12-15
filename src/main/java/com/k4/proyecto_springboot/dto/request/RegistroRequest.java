package com.k4.proyecto_springboot.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Datos para registrar un empleado")
public record RegistroRequest(
        @Schema(description = "Nombre completo", example = "Operador Prueba")
        @NotBlank @Size(max = 100) String nombre,
        @Schema(description = "Nombre de usuario único", example = "operador.prueba")
        @NotBlank @Size(min = 3, max = 60) String username,
        @Schema(description = "Correo electrónico único", example = "operador@logitrack.local")
        @NotBlank @Email @Size(max = 120) String email,
        @Schema(description = "Contraseña inicial", example = "ClaveSegura123*", format = "password")
        @NotBlank @Size(min = 8, max = 100) String password,
        @Schema(description = "Bodega que se asignará al empleado", example = "1", nullable = true)
        Long bodegaId
) {}
