package com.k4.proyecto_springboot.controller;

import com.k4.proyecto_springboot.dto.request.MovimientoInventarioRequest;
import com.k4.proyecto_springboot.dto.response.InventarioBodegaResponse;
import com.k4.proyecto_springboot.dto.response.MovimientoInventarioResponse;
import com.k4.proyecto_springboot.service.InventarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/inventarios")
@RequiredArgsConstructor
public class InventarioController {
    private final InventarioService service;

    @GetMapping
    public List<InventarioBodegaResponse> listar(@RequestParam(required = false) Long bodegaId) { return service.listarExistencias(bodegaId); }

    @GetMapping("/movimientos")
    public List<MovimientoInventarioResponse> movimientos() { return service.listarMovimientos(); }

    @PostMapping("/movimientos")
    @ResponseStatus(HttpStatus.CREATED)
    public MovimientoInventarioResponse registrar(@Valid @RequestBody MovimientoInventarioRequest request, Authentication authentication) {
        return service.registrarMovimiento(request, authentication.getName());
    }
}
