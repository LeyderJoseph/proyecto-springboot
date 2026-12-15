package com.k4.proyecto_springboot.service.impl;

import com.k4.proyecto_springboot.dto.response.InventarioBodegaResponse;
import com.k4.proyecto_springboot.dto.response.StockBodegaResponse;
import com.k4.proyecto_springboot.dto.response.ProductoMasMovidoResponse;
import com.k4.proyecto_springboot.model.InventarioBodega;
import com.k4.proyecto_springboot.repository.InventarioBodegaRepository;
import com.k4.proyecto_springboot.repository.MovimientoInventarioRepository;
import com.k4.proyecto_springboot.service.ReporteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReporteServiceImpl implements ReporteService {
    private final InventarioBodegaRepository inventarioRepository;
    private final MovimientoInventarioRepository movimientoRepository;

    @Override
    public List<InventarioBodegaResponse> productosConStockBajo(Integer limite) {
        int limiteValidado = limite == null ? 10 : limite;
        if (limiteValidado < 1) {
            throw new IllegalArgumentException("El límite debe ser mayor que cero");
        }
        return inventarioRepository.findByCantidadLessThan(limiteValidado).stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public List<StockBodegaResponse> stockTotalPorBodega() {
        return inventarioRepository.calcularStockTotalPorBodega();
    }

    @Override
    public List<ProductoMasMovidoResponse> productosMasMovidos(Integer limite, LocalDateTime desde, LocalDateTime hasta) {
        int limiteValidado = limite == null ? 5 : limite;
        if (limiteValidado < 1) {
            throw new IllegalArgumentException("El límite debe ser mayor que cero");
        }
        if (desde != null && hasta != null && desde.isAfter(hasta)) {
            throw new IllegalArgumentException("La fecha inicial no puede ser posterior a la fecha final");
        }
        return movimientoRepository.productosMasMovidos(desde, hasta).stream()
                .limit(limiteValidado)
                .toList();
    }

    private InventarioBodegaResponse toResponse(InventarioBodega inventario) {
        return new InventarioBodegaResponse(
                inventario.getId(),
                inventario.getBodega().getId(),
                inventario.getBodega().getNombre(),
                inventario.getProducto().getId(),
                inventario.getProducto().getSku(),
                inventario.getProducto().getNombre(),
                inventario.getCantidad());
    }
}
