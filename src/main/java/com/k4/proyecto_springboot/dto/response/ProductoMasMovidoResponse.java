package com.k4.proyecto_springboot.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Producto ordenado por cantidad de movimientos")
public record ProductoMasMovidoResponse(Long productoId, String productoSku, String productoNombre,
                                         Long cantidadMovimientos, Long unidadesMovidas) { }
