package com.k4.proyecto_springboot.service;
import com.k4.proyecto_springboot.dto.request.LoginRequest;
import com.k4.proyecto_springboot.dto.request.RegistroRequest;
import com.k4.proyecto_springboot.dto.response.AuthResponse;
public interface AuthService { void registrar(RegistroRequest request); AuthResponse login(LoginRequest request); }
