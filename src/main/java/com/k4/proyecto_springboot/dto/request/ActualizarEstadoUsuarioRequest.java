package com.k4.proyecto_springboot.dto.request;
import com.k4.proyecto_springboot.model.EstadoUsuario; import jakarta.validation.constraints.NotNull;
public record ActualizarEstadoUsuarioRequest(@NotNull EstadoUsuario estado) {}
