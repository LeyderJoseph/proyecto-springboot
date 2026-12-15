package com.k4.proyecto_springboot.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.k4.proyecto_springboot.dto.response.AuditoriaResponse;
import com.k4.proyecto_springboot.model.Auditoria;
import com.k4.proyecto_springboot.model.TipoOperacionAuditoria;
import com.k4.proyecto_springboot.model.Usuario;
import com.k4.proyecto_springboot.repository.AuditoriaRepository;
import com.k4.proyecto_springboot.repository.UsuarioRepository;
import com.k4.proyecto_springboot.service.AuditoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuditoriaServiceImpl implements AuditoriaService {
    private final AuditoriaRepository auditoriaRepository;
    private final UsuarioRepository usuarioRepository;
    private final ObjectMapper objectMapper;

    @Override
    public void registrar(TipoOperacionAuditoria operacion, String entidad, Long entidadId, Object anterior, Object nuevo) {
        registrarComo(usuarioActual(), operacion, entidad, entidadId, anterior, nuevo);
    }

    @Override
    public void registrarComo(String username, TipoOperacionAuditoria operacion, String entidad, Long entidadId, Object anterior, Object nuevo) {
        Auditoria auditoria = new Auditoria();
        auditoria.setOperacion(operacion);
        auditoria.setEntidad(entidad);
        auditoria.setEntidadId(entidadId);
        auditoria.setUsuarioNombre(username);
        auditoria.setUsuario(usuarioRepository.findByUsername(username).orElse(null));
        auditoria.setValorAnterior(aJson(anterior));
        auditoria.setValorNuevo(aJson(nuevo));
        auditoriaRepository.save(auditoria);
    }

    @Override
    public List<AuditoriaResponse> listar(TipoOperacionAuditoria operacion, String entidad, String usuario,
                                           LocalDateTime desde, LocalDateTime hasta) {
        return auditoriaRepository.buscar(operacion, entidad, usuario, desde, hasta).stream()
                .map(a -> new AuditoriaResponse(a.getId(), a.getOperacion(), a.getEntidad(), a.getEntidadId(),
                        a.getFecha(), a.getUsuarioNombre(), a.getValorAnterior(), a.getValorNuevo()))
                .toList();
    }

    private String usuarioActual() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || authentication instanceof AnonymousAuthenticationToken || !authentication.isAuthenticated()) {
            return "SISTEMA";
        }
        return authentication.getName();
    }

    private String aJson(Object valor) {
        if (valor == null) return null;
        try {
            return objectMapper.writeValueAsString(valor);
        } catch (JsonProcessingException exception) {
            throw new IllegalStateException("No fue posible generar la auditoría en JSON", exception);
        }
    }
}
