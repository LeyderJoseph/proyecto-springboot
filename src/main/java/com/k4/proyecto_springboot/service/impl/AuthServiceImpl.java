package com.k4.proyecto_springboot.service.impl;
import com.k4.proyecto_springboot.dto.request.*;
import com.k4.proyecto_springboot.dto.response.AuthResponse;
import com.k4.proyecto_springboot.exception.AccountAccessException;
import com.k4.proyecto_springboot.exception.ResourceNotFoundException;
import com.k4.proyecto_springboot.model.*;
import com.k4.proyecto_springboot.repository.*;
import com.k4.proyecto_springboot.security.JwtService;
import com.k4.proyecto_springboot.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
 private final UsuarioRepository usuarios; private final BodegaRepository bodegas; private final PasswordEncoder encoder; private final JwtService jwt;
 public void registrar(RegistroRequest r){
  if(usuarios.existsByUsername(r.username().trim())) throw new IllegalArgumentException("El nombre de usuario ya existe");
  if(usuarios.existsByEmail(r.email().trim())) throw new IllegalArgumentException("El correo ya está registrado");
  Usuario u=new Usuario(); u.setNombre(r.nombre().trim());u.setUsername(r.username().trim());u.setEmail(r.email().trim());u.setPassword(encoder.encode(r.password()));u.setRol(Rol.EMPLEADO);u.setEstado(EstadoUsuario.PENDIENTE);
  if(r.bodegaId()!=null)u.setBodega(bodegas.findById(r.bodegaId()).orElseThrow(()->new ResourceNotFoundException("Bodega no encontrada: "+r.bodegaId())));usuarios.save(u);
 }
 public AuthResponse login(LoginRequest r){
  Usuario u=usuarios.findByUsernameOrEmail(r.username().trim(),r.username().trim()).orElseThrow(()->new BadCredentialsException("Usuario o contraseña incorrectos"));
  if(!encoder.matches(r.password(),u.getPassword()))throw new BadCredentialsException("Usuario o contraseña incorrectos");
  if(u.getEstado()==EstadoUsuario.PENDIENTE)throw new AccountAccessException("Tu cuenta está en espera de aprobación");
  if(u.getEstado()==EstadoUsuario.INACTIVO)throw new AccountAccessException("Tu cuenta está deshabilitada");
  if(u.getEstado()==EstadoUsuario.ELIMINADO)throw new AccountAccessException("Tu solicitud fue rechazada");
  return new AuthResponse(jwt.create(u.getUsername()),"Bearer",u.getUsername(),u.getRol().name());
 }
}
