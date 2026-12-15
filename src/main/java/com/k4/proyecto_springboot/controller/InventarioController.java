package com.k4.proyecto_springboot.controller;

import com.k4.proyecto_springboot.dto.request.MovimientoInventarioRequest;
import com.k4.proyecto_springboot.dto.response.InventarioBodegaResponse;
import com.k4.proyecto_springboot.dto.response.MovimientoInventarioResponse;
import com.k4.proyecto_springboot.model.TipoMovimiento;
import com.k4.proyecto_springboot.service.InventarioService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/inventarios")
@RequiredArgsConstructor
@Tag(name = "Inventario", description = "Existencias y movimientos de inventario")
public class InventarioController {
    private final InventarioService service;

    @GetMapping
    public List<InventarioBodegaResponse> listar(@RequestParam(required = false) Long bodegaId) { return service.listarExistencias(bodegaId); }

    @GetMapping("/movimientos")
    @PreAuthorize("hasAnyRole('ADMIN', 'EMPLEADO')")
    public List<MovimientoInventarioResponse> movimientos(
            @RequestParam(required = false) TipoMovimiento tipo,
            @RequestParam(required = false) Long productoId,
            @RequestParam(required = false) Long bodegaId,
            @RequestParam(required = false) String usuario,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime desde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime hasta) {
        return service.listarMovimientos(tipo, productoId, bodegaId, usuario, desde, hasta);
    }

    @PostMapping("/movimientos")
    @ResponseStatus(HttpStatus.CREATED)
    public MovimientoInventarioResponse registrar(@Valid @RequestBody MovimientoInventarioRequest request, Authentication authentication) {
        return service.registrarMovimiento(request, authentication.getName());
    }
}
