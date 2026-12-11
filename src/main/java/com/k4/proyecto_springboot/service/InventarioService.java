package com.k4.proyecto_springboot.service;

import com.k4.proyecto_springboot.dto.request.MovimientoInventarioRequest;
import com.k4.proyecto_springboot.dto.response.InventarioBodegaResponse;
import com.k4.proyecto_springboot.dto.response.MovimientoInventarioResponse;

import java.util.List;

public interface InventarioService {
    MovimientoInventarioResponse registrarMovimiento(MovimientoInventarioRequest request, String username);
    List<InventarioBodegaResponse> listarExistencias(Long bodegaId);
    List<MovimientoInventarioResponse> listarMovimientos();
}
