package com.k4.proyecto_springboot.dto.request;

import jakarta.validation.constraints.NotBlank;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Credenciales para iniciar sesión")
public record LoginRequest(
        @Schema(description = "Nombre de usuario o correo", example = "admin")
        @NotBlank String username,
        @Schema(description = "Contraseña de la cuenta", example = "Admin123*", format = "password")
        @NotBlank String password) {}
