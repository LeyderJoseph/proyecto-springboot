package com.k4.proyecto_springboot.service;

import com.k4.proyecto_springboot.dto.request.CategoriaRequest;
import com.k4.proyecto_springboot.dto.response.CategoriaResponse;

import java.util.List;

public interface CategoriaService {
    CategoriaResponse crear(CategoriaRequest request);
    List<CategoriaResponse> listar();
    CategoriaResponse buscarPorId(Long id);
    CategoriaResponse actualizar(Long id, CategoriaRequest request);
    void eliminar(Long id);
}
