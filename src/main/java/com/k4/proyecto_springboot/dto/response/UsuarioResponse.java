package com.k4.proyecto_springboot.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Información pública de un usuario")
public record UsuarioResponse(Long id, String nombre, String username, String email,
                              String rol, String estado, Long bodegaId) {}
