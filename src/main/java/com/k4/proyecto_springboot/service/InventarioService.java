package com.k4.proyecto_springboot.service;

import com.k4.proyecto_springboot.dto.request.MovimientoInventarioRequest;
import com.k4.proyecto_springboot.dto.response.InventarioBodegaResponse;
import com.k4.proyecto_springboot.dto.response.MovimientoInventarioResponse;
import com.k4.proyecto_springboot.model.TipoMovimiento;

import java.time.LocalDateTime;
import java.util.List;

public interface InventarioService {
    MovimientoInventarioResponse registrarMovimiento(MovimientoInventarioRequest request, String username);
    List<InventarioBodegaResponse> listarExistencias(Long bodegaId);
    List<MovimientoInventarioResponse> listarMovimientos(
            TipoMovimiento tipo,
            Long productoId,
            Long bodegaId,
            String usuario,
            LocalDateTime desde,
            LocalDateTime hasta);
}
