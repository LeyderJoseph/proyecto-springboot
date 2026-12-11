package com.k4.proyecto_springboot.dto.request;

import com.k4.proyecto_springboot.model.TipoMovimiento;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MovimientoInventarioRequest {
    @NotNull private TipoMovimiento tipo;
    @NotNull private Long productoId;
    private Long bodegaOrigenId;
    private Long bodegaDestinoId;
    @NotNull @Min(1) private Integer cantidad;
    @Size(max = 300) private String observacion;
}
