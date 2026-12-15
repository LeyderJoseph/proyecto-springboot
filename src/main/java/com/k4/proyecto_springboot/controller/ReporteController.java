package com.k4.proyecto_springboot.controller;

import com.k4.proyecto_springboot.dto.response.InventarioBodegaResponse;
import com.k4.proyecto_springboot.dto.response.StockBodegaResponse;
import com.k4.proyecto_springboot.dto.response.ProductoMasMovidoResponse;
import com.k4.proyecto_springboot.service.ReporteService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/reportes")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Reportes", description = "Indicadores y reportes de inventario")
public class ReporteController {
    private final ReporteService reporteService;

    @GetMapping("/stock-bajo")
    public List<InventarioBodegaResponse> productosConStockBajo(
            @RequestParam(required = false, defaultValue = "10") Integer limite) {
        return reporteService.productosConStockBajo(limite);
    }

    @GetMapping("/stock-por-bodega")
    public List<StockBodegaResponse> stockTotalPorBodega() {
        return reporteService.stockTotalPorBodega();
    }

    @GetMapping("/productos-mas-movidos")
    public List<ProductoMasMovidoResponse> productosMasMovidos(
            @RequestParam(required = false, defaultValue = "5") Integer limite,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime desde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime hasta) {
        return reporteService.productosMasMovidos(limite, desde, hasta);
    }
}
