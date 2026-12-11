package com.k4.proyecto_springboot.service.impl;

import com.k4.proyecto_springboot.dto.request.MovimientoInventarioRequest;
import com.k4.proyecto_springboot.dto.response.InventarioBodegaResponse;
import com.k4.proyecto_springboot.dto.response.MovimientoInventarioResponse;
import com.k4.proyecto_springboot.exception.ResourceNotFoundException;
import com.k4.proyecto_springboot.model.Bodega;
import com.k4.proyecto_springboot.model.InventarioBodega;
import com.k4.proyecto_springboot.model.MovimientoInventario;
import com.k4.proyecto_springboot.model.Producto;
import com.k4.proyecto_springboot.model.Usuario;
import com.k4.proyecto_springboot.repository.BodegaRepository;
import com.k4.proyecto_springboot.repository.InventarioBodegaRepository;
import com.k4.proyecto_springboot.repository.MovimientoInventarioRepository;
import com.k4.proyecto_springboot.repository.ProductoRepository;
import com.k4.proyecto_springboot.repository.UsuarioRepository;
import com.k4.proyecto_springboot.service.InventarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class InventarioServiceImpl implements InventarioService {
    private final InventarioBodegaRepository inventarioRepository;
    private final MovimientoInventarioRepository movimientoRepository;
    private final BodegaRepository bodegaRepository;
    private final ProductoRepository productoRepository;
    private final UsuarioRepository usuarioRepository;

    @Override
    public MovimientoInventarioResponse registrarMovimiento(MovimientoInventarioRequest request, String username) {
        Producto producto = productoRepository.findById(request.getProductoId()).orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));
        Usuario usuario = usuarioRepository.findByUsername(username).orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
        Bodega origen = buscarBodega(request.getBodegaOrigenId());
        Bodega destino = buscarBodega(request.getBodegaDestinoId());
        validarMovimiento(request, origen, destino);
        if (origen != null) descontar(origen, producto, request.getCantidad());
        if (destino != null) sumar(destino, producto, request.getCantidad());

        MovimientoInventario movimiento = new MovimientoInventario();
        movimiento.setTipo(request.getTipo());
        movimiento.setProducto(producto);
        movimiento.setBodegaOrigen(origen);
        movimiento.setBodegaDestino(destino);
        movimiento.setCantidad(request.getCantidad());
        movimiento.setObservacion(request.getObservacion());
        movimiento.setUsuario(usuario);
        return toResponse(movimientoRepository.save(movimiento));
    }

    @Override
    @Transactional(readOnly = true)
    public List<InventarioBodegaResponse> listarExistencias(Long bodegaId) {
        List<InventarioBodega> existencias = bodegaId == null ? inventarioRepository.findAll() : inventarioRepository.findAllByBodegaId(bodegaId);
        return existencias.stream().map(this::toInventarioResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovimientoInventarioResponse> listarMovimientos() {
        return movimientoRepository.findAllByOrderByFechaDesc().stream().map(this::toResponse).toList();
    }

    private void validarMovimiento(MovimientoInventarioRequest request, Bodega origen, Bodega destino) {
        switch (request.getTipo()) {
            case ENTRADA -> { if (origen != null || destino == null) throw new IllegalArgumentException("Una entrada requiere únicamente bodega destino"); }
            case SALIDA -> { if (origen == null || destino != null) throw new IllegalArgumentException("Una salida requiere únicamente bodega origen"); }
            case TRASLADO -> { if (origen == null || destino == null || origen.getId().equals(destino.getId())) throw new IllegalArgumentException("Un traslado requiere dos bodegas diferentes"); }
        }
    }

    private Bodega buscarBodega(Long id) {
        return id == null ? null : bodegaRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Bodega no encontrada"));
    }

    private void descontar(Bodega bodega, Producto producto, Integer cantidad) {
        InventarioBodega inventario = inventarioRepository.findByBodegaIdAndProductoId(bodega.getId(), producto.getId()).orElseThrow(() -> new IllegalArgumentException("No hay existencias de este producto en la bodega de origen"));
        if (inventario.getCantidad() < cantidad) throw new IllegalArgumentException("Existencias insuficientes para realizar el movimiento");
        inventario.setCantidad(inventario.getCantidad() - cantidad);
    }

    private void sumar(Bodega bodega, Producto producto, Integer cantidad) {
        InventarioBodega inventario = inventarioRepository.findByBodegaIdAndProductoId(bodega.getId(), producto.getId()).orElseGet(() -> {
            InventarioBodega nuevo = new InventarioBodega();
            nuevo.setBodega(bodega);
            nuevo.setProducto(producto);
            nuevo.setCantidad(0);
            return nuevo;
        });
        inventario.setCantidad(inventario.getCantidad() + cantidad);
        inventarioRepository.save(inventario);
    }

    private InventarioBodegaResponse toInventarioResponse(InventarioBodega i) {
        return new InventarioBodegaResponse(i.getId(), i.getBodega().getId(), i.getBodega().getNombre(), i.getProducto().getId(), i.getProducto().getSku(), i.getProducto().getNombre(), i.getCantidad());
    }

    private MovimientoInventarioResponse toResponse(MovimientoInventario m) {
        return new MovimientoInventarioResponse(m.getId(), m.getTipo(), m.getProducto().getId(), m.getProducto().getSku(), m.getBodegaOrigen() == null ? null : m.getBodegaOrigen().getId(), m.getBodegaOrigen() == null ? null : m.getBodegaOrigen().getNombre(), m.getBodegaDestino() == null ? null : m.getBodegaDestino().getId(), m.getBodegaDestino() == null ? null : m.getBodegaDestino().getNombre(), m.getCantidad(), m.getObservacion(), m.getFecha(), m.getUsuario().getUsername());
    }
}
