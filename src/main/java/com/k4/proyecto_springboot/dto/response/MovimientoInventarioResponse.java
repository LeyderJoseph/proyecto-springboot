package com.k4.proyecto_springboot.dto.response;

import com.k4.proyecto_springboot.model.TipoMovimiento;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;

@Schema(description = "Movimiento de entrada, salida o traslado registrado")
public record MovimientoInventarioResponse(Long id, TipoMovimiento tipo, Long productoId, String productoSku,
                                            Long bodegaOrigenId, String bodegaOrigenNombre, Long bodegaDestinoId,
                                            String bodegaDestinoNombre, Integer cantidad, String observacion,
                                            LocalDateTime fecha, String usuario) { }
