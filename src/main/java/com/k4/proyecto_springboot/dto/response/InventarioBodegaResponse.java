package com.k4.proyecto_springboot.dto.response;

public record InventarioBodegaResponse(Long id, Long bodegaId, String bodegaNombre, Long productoId,
                                       String productoSku, String productoNombre, Integer cantidad) { }
