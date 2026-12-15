package com.k4.proyecto_springboot.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Existencias de un producto en una bodega")
public record InventarioBodegaResponse(Long id, Long bodegaId, String bodegaNombre, Long productoId,
                                       String productoSku, String productoNombre, Integer cantidad) { }
