package com.k4.proyecto_springboot.dto.response;

public record ProductoMasMovidoResponse(Long productoId, String productoSku, String productoNombre,
                                         Long cantidadMovimientos, Long unidadesMovidas) { }
