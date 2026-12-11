package com.k4.proyecto_springboot.service;

import com.k4.proyecto_springboot.dto.request.BodegaRequest;
import com.k4.proyecto_springboot.dto.response.BodegaResponse;

import java.util.List;

public interface BodegaService {
    BodegaResponse crear(BodegaRequest request);
    List<BodegaResponse> listar();
    BodegaResponse buscarPorId(Long id);
    BodegaResponse actualizar(Long id, BodegaRequest request);
    void eliminar(Long id);
}
