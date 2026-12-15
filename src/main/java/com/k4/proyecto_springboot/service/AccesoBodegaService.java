package com.k4.proyecto_springboot.service;

import com.k4.proyecto_springboot.exception.ResourceNotFoundException;
import com.k4.proyecto_springboot.model.Usuario;
import com.k4.proyecto_springboot.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccesoBodegaService {
    private final UsuarioRepository usuarioRepository;

    public boolean esAdmin() {
        return usuarioActual().getRol().name().equals("ADMIN");
    }

    public Long bodegaDelEmpleado() {
        Usuario usuario = usuarioActual();
        if (usuario.getBodega() == null) {
            throw new AccessDeniedException("El empleado no tiene una bodega asignada");
        }
        return usuario.getBodega().getId();
    }

    public void validarAccesoBodega(Long bodegaId) {
        if (esAdmin()) return;
        if (!bodegaDelEmpleado().equals(bodegaId)) {
            throw new AccessDeniedException("Solo puedes consultar u operar la bodega que tienes asignada");
        }
    }

    private Usuario usuarioActual() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new AccessDeniedException("Debes iniciar sesión para acceder a una bodega");
        }
        return usuarioRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario autenticado no encontrado"));
    }
}
