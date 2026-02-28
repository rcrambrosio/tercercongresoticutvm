package com.richierichdev.tercercongresoticutvm.dto;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Schema(name = "CrearTransferenciaRequest", description = "Solicitud para crear una transferencia bancaria.")
public record CrearTransferenciaRequest(

    @Schema(description = "ID de la cuenta origen", example = "1")
    @NotNull(message = "origenId es obligatorio")
    Long origenId,

    @Schema(description = "ID de la cuenta destino", example = "2")
    @NotNull(message = "destinoId es obligatorio")
    Long destinoId,

    @Schema(description = "Monto a transferir (mayor a 0)", example = "250.00")
    @NotNull(message = "monto es obligatorio")
    @DecimalMin(value = "0.01", message = "monto debe ser mayor a 0")
    BigDecimal monto,

    @Schema(description = "Concepto o referencia de la transferencia", example = "Pago de servicios")
    @NotBlank(message = "concepto es obligatorio")
    String concepto
) {}