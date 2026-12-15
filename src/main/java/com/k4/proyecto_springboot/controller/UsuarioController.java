package com.k4.proyecto_springboot.controller;

import com.k4.proyecto_springboot.dto.request.ActualizarBodegaUsuarioRequest;
import com.k4.proyecto_springboot.dto.request.ActualizarEstadoUsuarioRequest;
import com.k4.proyecto_springboot.dto.response.UsuarioResponse;
import com.k4.proyecto_springboot.exception.ResourceNotFoundException;
import com.k4.proyecto_springboot.model.TipoOperacionAuditoria;
import com.k4.proyecto_springboot.model.Usuario;
import com.k4.proyecto_springboot.repository.BodegaRepository;
import com.k4.proyecto_springboot.repository.UsuarioRepository;
import com.k4.proyecto_springboot.service.AuditoriaService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Usuarios", description = "Aprobación y asignación de usuarios")
public class UsuarioController {
    private final UsuarioRepository usuarios;
    private final BodegaRepository bodegas;
    private final AuditoriaService auditoriaService;

    @GetMapping
    public List<UsuarioResponse> listar() {
        return usuarios.findAll().stream().map(this::toResponse).toList();
    }

    @PatchMapping("/{id}/estado")
    @Transactional
    public UsuarioResponse estado(@PathVariable Long id, @Valid @RequestBody ActualizarEstadoUsuarioRequest request) {
        Usuario usuario = buscarUsuario(id);
        UsuarioResponse anterior = toResponse(usuario);
        usuario.setEstado(request.estado());
        UsuarioResponse response = toResponse(usuarios.save(usuario));
        auditoriaService.registrar(TipoOperacionAuditoria.UPDATE, "Usuario", id, anterior, response);
        return response;
    }

    @PatchMapping("/{id}/bodega")
    @Transactional
    public UsuarioResponse asignarBodega(@PathVariable Long id, @RequestBody ActualizarBodegaUsuarioRequest request) {
        Usuario usuario = buscarUsuario(id);
        UsuarioResponse anterior = toResponse(usuario);
        usuario.setBodega(request.bodegaId() == null ? null : bodegas.findById(request.bodegaId())
                .orElseThrow(() -> new ResourceNotFoundException("Bodega no encontrada: " + request.bodegaId())));
        UsuarioResponse response = toResponse(usuarios.save(usuario));
        auditoriaService.registrar(TipoOperacionAuditoria.UPDATE, "Usuario", id, anterior, response);
        return response;
    }

    private Usuario buscarUsuario(Long id) {
        return usuarios.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Usuario no encontrado: " + id));
    }

    private UsuarioResponse toResponse(Usuario usuario) {
        return new UsuarioResponse(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getUsername(),
                usuario.getEmail(),
                usuario.getRol().name(),
                usuario.getEstado().name(),
                usuario.getBodega() == null ? null : usuario.getBodega().getId());
    }
}
