package com.k4.proyecto_springboot.service.impl;

import com.k4.proyecto_springboot.dto.request.ProductoRequest;
import com.k4.proyecto_springboot.dto.response.ProductoResponse;
import com.k4.proyecto_springboot.exception.ResourceNotFoundException;
import com.k4.proyecto_springboot.model.Categoria;
import com.k4.proyecto_springboot.model.Producto;
import com.k4.proyecto_springboot.repository.CategoriaRepository;
import com.k4.proyecto_springboot.repository.ProductoRepository;
import com.k4.proyecto_springboot.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {
    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    @Override
    public ProductoResponse crear(ProductoRequest request) {
        validarSkuDisponible(request.sku(), null);
        Producto producto = new Producto();
        aplicar(request, producto);
        return toResponse(productoRepository.save(producto));
    }

    @Override
    public List<ProductoResponse> listar() {
        return productoRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public ProductoResponse buscarPorId(Long id) {
        return toResponse(encontrar(id));
    }

    @Override
    public ProductoResponse actualizar(Long id, ProductoRequest request) {
        Producto producto = encontrar(id);
        validarSkuDisponible(request.sku(), id);
        aplicar(request, producto);
        return toResponse(productoRepository.save(producto));
    }

    @Override
    public void eliminar(Long id) {
        productoRepository.delete(encontrar(id));
    }

    private Producto encontrar(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado: " + id));
    }

    private Categoria encontrarCategoria(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada: " + id));
    }

    private void validarSkuDisponible(String sku, Long idActual) {
        boolean existe = productoRepository.existsBySkuIgnoreCase(sku.trim());
        if (existe && (idActual == null || !encontrar(idActual).getSku().equalsIgnoreCase(sku.trim()))) {
            throw new IllegalArgumentException("Ya existe un producto con ese SKU");
        }
    }

    private void aplicar(ProductoRequest request, Producto producto) {
        producto.setSku(request.sku().trim());
        producto.setNombre(request.nombre().trim());
        producto.setTalla(request.talla().trim());
        producto.setColor(request.color().trim());
        producto.setPrecio(request.precio());
        producto.setCategoria(encontrarCategoria(request.categoriaId()));
    }

    private ProductoResponse toResponse(Producto producto) {
        Categoria categoria = producto.getCategoria();
        return new ProductoResponse(producto.getId(), producto.getSku(), producto.getNombre(), producto.getTalla(),
                producto.getColor(), producto.getPrecio(), categoria.getId(), categoria.getNombre());
    }
}
