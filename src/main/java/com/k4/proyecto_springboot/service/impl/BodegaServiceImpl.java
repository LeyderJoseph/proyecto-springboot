package com.k4.proyecto_springboot.service.impl;

import com.k4.proyecto_springboot.dto.request.BodegaRequest;
import com.k4.proyecto_springboot.dto.response.BodegaResponse;
import com.k4.proyecto_springboot.exception.ResourceNotFoundException;
import com.k4.proyecto_springboot.model.Bodega;
import com.k4.proyecto_springboot.model.EstadoUsuario;
import com.k4.proyecto_springboot.model.Usuario;
import com.k4.proyecto_springboot.repository.BodegaRepository;
import com.k4.proyecto_springboot.repository.UsuarioRepository;
import com.k4.proyecto_springboot.service.BodegaService;
import com.k4.proyecto_springboot.service.AuditoriaService;
import com.k4.proyecto_springboot.service.AccesoBodegaService;
import com.k4.proyecto_springboot.model.TipoOperacionAuditoria;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BodegaServiceImpl implements BodegaService {
    private final BodegaRepository bodegaRepository;
    private final UsuarioRepository usuarioRepository;
    private final AuditoriaService auditoriaService;
    private final AccesoBodegaService accesoBodegaService;

    @Override
    public BodegaResponse crear(BodegaRequest request) {
        validarNombreDisponible(request.nombre(), null);
        Bodega bodega = new Bodega();
        aplicar(request, bodega);
        BodegaResponse response = toResponse(bodegaRepository.save(bodega));
        auditoriaService.registrar(TipoOperacionAuditoria.INSERT, "Bodega", response.id(), null, response);
        return response;
    }

    @Override
    public List<BodegaResponse> listar() {
        if (accesoBodegaService.esAdmin()) {
            return bodegaRepository.findAll().stream().map(this::toResponse).toList();
        }
        return List.of(toResponse(encontrar(accesoBodegaService.bodegaDelEmpleado())));
    }

    @Override
    public BodegaResponse buscarPorId(Long id) {
        accesoBodegaService.validarAccesoBodega(id);
        return toResponse(encontrar(id));
    }

    @Override
    public BodegaResponse actualizar(Long id, BodegaRequest request) {
        Bodega bodega = encontrar(id);
        BodegaResponse anterior = toResponse(bodega);
        validarNombreDisponible(request.nombre(), id);
        aplicar(request, bodega);
        BodegaResponse response = toResponse(bodegaRepository.save(bodega));
        auditoriaService.registrar(TipoOperacionAuditoria.UPDATE, "Bodega", id, anterior, response);
        return response;
    }

    @Override
    public void eliminar(Long id) {
        BodegaResponse anterior = toResponse(encontrar(id));
        bodegaRepository.deleteById(id);
        auditoriaService.registrar(TipoOperacionAuditoria.DELETE, "Bodega", id, anterior, null);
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
        Usuario encargadoAnterior = bodega.getEncargado();
        Usuario nuevoEncargado = buscarEncargado(request.encargadoId());
        bodega.setNombre(request.nombre().trim());
        bodega.setDepartamento(request.departamento().trim());
        bodega.setCiudad(request.ciudad().trim());
        bodega.setCapacidad(request.capacidad());
        bodega.setEncargado(nuevoEncargado);

        if (encargadoAnterior != null && encargadoAnterior != nuevoEncargado && bodega.equals(encargadoAnterior.getBodega())) {
            encargadoAnterior.setBodega(null);
        }
        if (nuevoEncargado != null) {
            nuevoEncargado.setBodega(bodega);
        }
    }

    private Usuario buscarEncargado(Long encargadoId) {
        if (encargadoId == null) return null;
        Usuario usuario = usuarioRepository.findById(encargadoId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario encargado no encontrado: " + encargadoId));
        if (usuario.getEstado() != EstadoUsuario.ACTIVO) {
            throw new IllegalArgumentException("El encargado debe tener estado ACTIVO");
        }
        return usuario;
    }

    private BodegaResponse toResponse(Bodega bodega) {
        return new BodegaResponse(bodega.getId(), bodega.getNombre(), bodega.getDepartamento(), bodega.getCiudad(), bodega.getCapacidad(),
                bodega.getEncargado() == null ? null : bodega.getEncargado().getId(),
                bodega.getEncargado() == null ? null : bodega.getEncargado().getUsername());
    }
}
