package com.k4.proyecto_springboot.service;

import com.k4.proyecto_springboot.dto.response.AuditoriaResponse;
import com.k4.proyecto_springboot.model.TipoOperacionAuditoria;

import java.time.LocalDateTime;
import java.util.List;

public interface AuditoriaService {
    void registrar(TipoOperacionAuditoria operacion, String entidad, Long entidadId, Object anterior, Object nuevo);
    void registrarComo(String username, TipoOperacionAuditoria operacion, String entidad, Long entidadId, Object anterior, Object nuevo);
    List<AuditoriaResponse> listar(TipoOperacionAuditoria operacion, String entidad, String usuario,
                                   LocalDateTime desde, LocalDateTime hasta);
}
