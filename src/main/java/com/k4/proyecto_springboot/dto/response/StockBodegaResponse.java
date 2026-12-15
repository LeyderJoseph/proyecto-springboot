package com.k4.proyecto_springboot.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Stock total consolidado por bodega")
public record StockBodegaResponse(
        @Schema(example = "1") Long bodegaId,
        @Schema(example = "Bodega Central Bogotá") String bodegaNombre,
        @Schema(example = "24") Long unidadesTotales) { }
