package com.k4.proyecto_springboot.controller;

import com.k4.proyecto_springboot.dto.request.LoginRequest;
import com.k4.proyecto_springboot.dto.request.RegistroRequest;
import com.k4.proyecto_springboot.dto.response.AuthResponse;
import com.k4.proyecto_springboot.service.AuthService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "Autenticación", description = "Registro e inicio de sesión con JWT")
public class AuthController {

    private final AuthService auth;

    @PostMapping("/register")
    public ResponseEntity<Void> register(@Valid @RequestBody RegistroRequest request) {
        auth.registrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return auth.login(request);
    }
}
