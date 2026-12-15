package com.k4.proyecto_springboot.dto.request;

import com.k4.proyecto_springboot.model.TipoMovimiento;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "Datos para registrar una entrada, salida o traslado")
public class MovimientoInventarioRequest {
    @Schema(description = "Tipo de operación", example = "ENTRADA")
    @NotNull private TipoMovimiento tipo;
    @Schema(description = "ID del producto", example = "1")
    @NotNull private Long productoId;
    @Schema(description = "Bodega de origen; obligatoria para salida y traslado", example = "1", nullable = true)
    private Long bodegaOrigenId;
    @Schema(description = "Bodega de destino; obligatoria para entrada y traslado", example = "2", nullable = true)
    private Long bodegaDestinoId;
    @Schema(description = "Número de unidades a mover", example = "5")
    @NotNull @Min(1) private Integer cantidad;
    @Schema(description = "Nota opcional del movimiento", example = "Ingreso de proveedor", nullable = true)
    @Size(max = 300) private String observacion;
}
