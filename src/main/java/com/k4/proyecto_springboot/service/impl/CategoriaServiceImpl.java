package com.k4.proyecto_springboot.service.impl;

import com.k4.proyecto_springboot.dto.request.CategoriaRequest;
import com.k4.proyecto_springboot.dto.response.CategoriaResponse;
import com.k4.proyecto_springboot.exception.ResourceNotFoundException;
import com.k4.proyecto_springboot.model.Categoria;
import com.k4.proyecto_springboot.repository.CategoriaRepository;
import com.k4.proyecto_springboot.repository.ProductoRepository;
import com.k4.proyecto_springboot.service.AuditoriaService;
import com.k4.proyecto_springboot.service.CategoriaService;
import com.k4.proyecto_springboot.model.TipoOperacionAuditoria;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CategoriaServiceImpl implements CategoriaService {
    private final CategoriaRepository categoriaRepository;
    private final ProductoRepository productoRepository;
    private final AuditoriaService auditoriaService;

    @Override
    public CategoriaResponse crear(CategoriaRequest request) {
        validarNombreDisponible(request.nombre(), null);
        Categoria categoria = new Categoria();
        categoria.setNombre(request.nombre().trim());
        CategoriaResponse response = toResponse(categoriaRepository.save(categoria));
        auditoriaService.registrar(TipoOperacionAuditoria.INSERT, "Categoria", response.id(), null, response);
        return response;
    }

    @Override
    public List<CategoriaResponse> listar() {
        return categoriaRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public CategoriaResponse buscarPorId(Long id) {
        return toResponse(encontrar(id));
    }

    @Override
    public CategoriaResponse actualizar(Long id, CategoriaRequest request) {
        Categoria categoria = encontrar(id);
        CategoriaResponse anterior = toResponse(categoria);
        validarNombreDisponible(request.nombre(), id);
        categoria.setNombre(request.nombre().trim());
        CategoriaResponse response = toResponse(categoriaRepository.save(categoria));
        auditoriaService.registrar(TipoOperacionAuditoria.UPDATE, "Categoria", id, anterior, response);
        return response;
    }

    @Override
    public void eliminar(Long id) {
        if (productoRepository.existsByCategoriaId(id)) {
            throw new IllegalArgumentException("No se puede eliminar una categoría con productos asociados");
        }
        CategoriaResponse anterior = toResponse(encontrar(id));
        categoriaRepository.deleteById(id);
        auditoriaService.registrar(TipoOperacionAuditoria.DELETE, "Categoria", id, anterior, null);
    }

    private Categoria encontrar(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada: " + id));
    }

    private void validarNombreDisponible(String nombre, Long idActual) {
        boolean existe = categoriaRepository.existsByNombreIgnoreCase(nombre.trim());
        if (existe && (idActual == null || !encontrar(idActual).getNombre().equalsIgnoreCase(nombre.trim()))) {
            throw new IllegalArgumentException("Ya existe una categoría con ese nombre");
        }
    }

    private CategoriaResponse toResponse(Categoria categoria) {
        return new CategoriaResponse(categoria.getId(), categoria.getNombre());
    }
}
