package com.k4.proyecto_springboot.service;

import com.k4.proyecto_springboot.dto.request.ProductoRequest;
import com.k4.proyecto_springboot.dto.response.ProductoResponse;

import java.util.List;

public interface ProductoService {
    ProductoResponse crear(ProductoRequest request);
    List<ProductoResponse> listar();
    ProductoResponse buscarPorId(Long id);
    ProductoResponse actualizar(Long id, ProductoRequest request);
    void eliminar(Long id);
}
