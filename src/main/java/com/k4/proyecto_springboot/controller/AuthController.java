package com.k4.proyecto_springboot.controller;
import com.k4.proyecto_springboot.dto.request.*; import com.k4.proyecto_springboot.dto.response.AuthResponse; import com.k4.proyecto_springboot.service.AuthService;
import jakarta.validation.Valid; import lombok.RequiredArgsConstructor; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/auth") @RequiredArgsConstructor public class AuthController { private final AuthService auth;
 @PostMapping("/register") public ResponseEntity<Void> register(@Valid @RequestBody RegistroRequest request){auth.registrar(request);return ResponseEntity.status(HttpStatus.CREATED).build();}
 @PostMapping("/login") public AuthResponse login(@Valid @RequestBody LoginRequest request){return auth.login(request);}
}
