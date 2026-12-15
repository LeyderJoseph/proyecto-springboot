package com.k4.proyecto_springboot.controller;

import com.k4.proyecto_springboot.dto.response.AuditoriaResponse;
import com.k4.proyecto_springboot.model.TipoOperacionAuditoria;
import com.k4.proyecto_springboot.service.AuditoriaService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/auditorias")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Auditoría", description = "Trazabilidad de operaciones del sistema")
public class AuditoriaController {
    private final AuditoriaService auditoriaService;

    @GetMapping
    public List<AuditoriaResponse> listar(
            @RequestParam(required = false) TipoOperacionAuditoria operacion,
            @RequestParam(required = false) String entidad,
            @RequestParam(required = false) String usuario,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime desde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime hasta) {
        return auditoriaService.listar(operacion, entidad, usuario, desde, hasta);
    }
}
