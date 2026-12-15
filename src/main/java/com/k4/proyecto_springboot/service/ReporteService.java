package com.k4.proyecto_springboot.service;

import com.k4.proyecto_springboot.dto.response.InventarioBodegaResponse;
import com.k4.proyecto_springboot.dto.response.StockBodegaResponse;
import com.k4.proyecto_springboot.dto.response.ProductoMasMovidoResponse;

import java.time.LocalDateTime;
import java.util.List;

public interface ReporteService {
    List<InventarioBodegaResponse> productosConStockBajo(Integer limite);
    List<StockBodegaResponse> stockTotalPorBodega();
    List<ProductoMasMovidoResponse> productosMasMovidos(Integer limite, LocalDateTime desde, LocalDateTime hasta);
}
