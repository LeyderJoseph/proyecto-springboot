package com.k4.proyecto_springboot.service.impl;

import com.k4.proyecto_springboot.dto.request.BodegaRequest;
import com.k4.proyecto_springboot.dto.response.BodegaResponse;
import com.k4.proyecto_springboot.exception.ResourceNotFoundException;
import com.k4.proyecto_springboot.model.Bodega;
import com.k4.proyecto_springboot.repository.BodegaRepository;
import com.k4.proyecto_springboot.service.BodegaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BodegaServiceImpl implements BodegaService {
    private final BodegaRepository bodegaRepository;

    @Override
    public BodegaResponse crear(BodegaRequest request) {
        validarNombreDisponible(request.nombre(), null);
        Bodega bodega = new Bodega();
        aplicar(request, bodega);
        return toResponse(bodegaRepository.save(bodega));
    }

    @Override
    public List<BodegaResponse> listar() {
        return bodegaRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public BodegaResponse buscarPorId(Long id) {
        return toResponse(encontrar(id));
    }

    @Override
    public BodegaResponse actualizar(Long id, BodegaRequest request) {
        Bodega bodega = encontrar(id);
        validarNombreDisponible(request.nombre(), id);
        aplicar(request, bodega);
        return toResponse(bodegaRepository.save(bodega));
    }

    @Override
    public void eliminar(Long id) {
        bodegaRepository.delete(encontrar(id));
    }

    private Bodega encontrar(Long id) {
        return bodegaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bodega no encontrada: " + id));
    }

    private void validarNombreDisponible(String nombre, Long idActual) {
        boolean existe = bodegaRepository.existsByNombreIgnoreCase(nombre.trim());
        if (existe && (idActual == null || !encontrar(idActual).getNombre().equalsIgnoreCase(nombre.trim()))) {
            throw new IllegalArgumentException("Ya existe una bodega con ese nombre");
        }
    }

    private void aplicar(BodegaRequest request, Bodega bodega) {
        bodega.setNombre(request.nombre().trim());
        bodega.setDepartamento(request.departamento().trim());
        bodega.setCiudad(request.ciudad().trim());
        bodega.setCapacidad(request.capacidad());
    }

    private BodegaResponse toResponse(Bodega bodega) {
        return new BodegaResponse(bodega.getId(), bodega.getNombre(), bodega.getDepartamento(), bodega.getCiudad(), bodega.getCapacidad());
    }
}
