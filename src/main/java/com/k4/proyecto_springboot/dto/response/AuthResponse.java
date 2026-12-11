package com.k4.proyecto_springboot.dto.response;

public record AuthResponse(String token, String tipo, String username, String rol) {}
