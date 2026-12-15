package com.k4.proyecto_springboot.dto.response;

import com.k4.proyecto_springboot.model.TipoOperacionAuditoria;

import java.time.LocalDateTime;

public record AuditoriaResponse(Long id, TipoOperacionAuditoria operacion, String entidad, Long entidadId,
                                LocalDateTime fecha, String usuario, String valorAnterior, String valorNuevo) {
}
