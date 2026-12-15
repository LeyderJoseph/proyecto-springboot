package com.k4.proyecto_springboot.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Respuesta de autenticación con token JWT")
public record AuthResponse(
        @Schema(description = "Token JWT", example = "eyJhbGciOiJIUzM4NCJ9...") String token,
        @Schema(description = "Tipo de token", example = "Bearer") String tipo,
        @Schema(description = "Usuario autenticado", example = "admin") String username,
        @Schema(description = "Rol del usuario", example = "ADMIN") String rol) {}
