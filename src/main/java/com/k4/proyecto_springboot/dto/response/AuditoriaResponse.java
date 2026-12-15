package com.k4.proyecto_springboot.dto.response;

import com.k4.proyecto_springboot.model.TipoOperacionAuditoria;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Evento de auditoría con valores anteriores y nuevos")
public record AuditoriaResponse(Long id, TipoOperacionAuditoria operacion, String entidad, Long entidadId,
                                LocalDateTime fecha, String usuario, String valorAnterior, String valorNuevo) {
}
