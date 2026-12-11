package com.k4.proyecto_springboot.dto.response;

import com.k4.proyecto_springboot.model.TipoMovimiento;
import java.time.LocalDateTime;

public record MovimientoInventarioResponse(Long id, TipoMovimiento tipo, Long productoId, String productoSku,
                                            Long bodegaOrigenId, String bodegaOrigenNombre, Long bodegaDestinoId,
                                            String bodegaDestinoNombre, Integer cantidad, String observacion,
                                            LocalDateTime fecha, String usuario) { }
