package com.k4.proyecto_springboot.controller;

import com.k4.proyecto_springboot.dto.request.BodegaRequest;
import com.k4.proyecto_springboot.dto.response.BodegaResponse;
import com.k4.proyecto_springboot.service.BodegaService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/bodegas")
@RequiredArgsConstructor
@Tag(name = "Bodegas", description = "Gestión de bodegas y sus encargados")
public class BodegaController {
    private final BodegaService bodegaService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BodegaResponse> crear(@Valid @RequestBody BodegaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bodegaService.crear(request));
    }

    @GetMapping
    public List<BodegaResponse> listar() { return bodegaService.listar(); }

    @GetMapping("/{id}")
    public BodegaResponse buscarPorId(@PathVariable Long id) { return bodegaService.buscarPorId(id); }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public BodegaResponse actualizar(@PathVariable Long id, @Valid @RequestBody BodegaRequest request) {
        return bodegaService.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        bodegaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
