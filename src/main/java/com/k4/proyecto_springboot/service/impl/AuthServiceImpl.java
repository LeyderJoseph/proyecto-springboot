package com.k4.proyecto_springboot.service.impl;

import com.k4.proyecto_springboot.dto.request.LoginRequest;
import com.k4.proyecto_springboot.dto.request.RegistroRequest;
import com.k4.proyecto_springboot.dto.response.AuthResponse;
import com.k4.proyecto_springboot.dto.response.UsuarioResponse;
import com.k4.proyecto_springboot.exception.AccountAccessException;
import com.k4.proyecto_springboot.exception.ResourceNotFoundException;
import com.k4.proyecto_springboot.model.EstadoUsuario;
import com.k4.proyecto_springboot.model.Rol;
import com.k4.proyecto_springboot.model.TipoOperacionAuditoria;
import com.k4.proyecto_springboot.model.Usuario;
import com.k4.proyecto_springboot.repository.BodegaRepository;
import com.k4.proyecto_springboot.repository.UsuarioRepository;
import com.k4.proyecto_springboot.security.JwtService;
import com.k4.proyecto_springboot.service.AuditoriaService;
import com.k4.proyecto_springboot.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UsuarioRepository usuarios;
    private final BodegaRepository bodegas;
    private final PasswordEncoder encoder;
    private final JwtService jwt;
    private final AuditoriaService auditoriaService;

    @Override
    public void registrar(RegistroRequest request) {
        if (usuarios.existsByUsername(request.username().trim())) {
            throw new IllegalArgumentException("El nombre de usuario ya existe");
        }
        if (usuarios.existsByEmail(request.email().trim())) {
            throw new IllegalArgumentException("El correo ya está registrado");
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(request.nombre().trim());
        usuario.setUsername(request.username().trim());
        usuario.setEmail(request.email().trim());
        usuario.setPassword(encoder.encode(request.password()));
        usuario.setRol(Rol.EMPLEADO);
        usuario.setEstado(EstadoUsuario.PENDIENTE);

        if (request.bodegaId() != null) {
            usuario.setBodega(bodegas.findById(request.bodegaId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Bodega no encontrada: " + request.bodegaId())));
        }

        usuario = usuarios.save(usuario);
        auditoriaService.registrarComo(
                "AUTOREGISTRO: " + usuario.getUsername(),
                TipoOperacionAuditoria.INSERT,
                "Usuario",
                usuario.getId(),
                null,
                toResponse(usuario));
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        Usuario usuario = usuarios.findByUsernameOrEmail(
                        request.username().trim(),
                        request.username().trim())
                .orElseThrow(() -> new BadCredentialsException(
                        "Usuario o contraseña incorrectos"));

        if (!encoder.matches(request.password(), usuario.getPassword())) {
            throw new BadCredentialsException("Usuario o contraseña incorrectos");
        }
        if (usuario.getEstado() == EstadoUsuario.PENDIENTE) {
            throw new AccountAccessException("Tu cuenta está en espera de aprobación");
        }
        if (usuario.getEstado() == EstadoUsuario.INACTIVO) {
            throw new AccountAccessException("Tu cuenta está deshabilitada");
        }
        if (usuario.getEstado() == EstadoUsuario.ELIMINADO) {
            throw new AccountAccessException("Tu solicitud fue rechazada");
        }

        return new AuthResponse(
                jwt.create(usuario.getUsername()),
                "Bearer",
                usuario.getUsername(),
                usuario.getRol().name());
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
