package com.k4.proyecto_springboot.security;

import com.k4.proyecto_springboot.model.EstadoUsuario;
import com.k4.proyecto_springboot.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor
public class UsuarioDetailsService implements UserDetailsService {
    private final UsuarioRepository usuarioRepository;
    @Override public UserDetails loadUserByUsername(String username) {
        var usuario = usuarioRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
        if (usuario.getEstado() != EstadoUsuario.ACTIVO) {
            throw new UsernameNotFoundException("Usuario sin acceso activo");
        }
        return User.withUsername(usuario.getUsername()).password(usuario.getPassword()).roles(usuario.getRol().name()).build();
    }
}
