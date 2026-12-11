package com.k4.proyecto_springboot.config;

import com.k4.proyecto_springboot.model.EstadoUsuario;
import com.k4.proyecto_springboot.model.Rol;
import com.k4.proyecto_springboot.model.Usuario;
import com.k4.proyecto_springboot.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class AdministradorInicialConfig {
    private final UsuarioRepository usuarios;
    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner crearAdministradorInicial(
            @Value("${app.bootstrap.admin.username}") String username,
            @Value("${app.bootstrap.admin.password}") String password,
            @Value("${app.bootstrap.admin.email}") String email) {
        return args -> {
            if (usuarios.existsByUsername(username)) return;
            Usuario admin = new Usuario();
            admin.setNombre("Administrador LogiTrack");
            admin.setUsername(username);
            admin.setEmail(email);
            admin.setPassword(passwordEncoder.encode(password));
            admin.setRol(Rol.ADMIN);
            admin.setEstado(EstadoUsuario.ACTIVO);
            usuarios.save(admin);
        };
    }
}
