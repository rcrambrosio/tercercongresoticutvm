package com.richierichdev.tercercongresoticutvm.dto;

import java.math.BigDecimal;

import com.richierichdev.tercercongresoticutvm.model.CuentaStatus;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "CuentaResponse", description = "Representación de una cuenta bancaria.")
public record CuentaResponse(

    @Schema(description = "ID de la cuenta", example = "1")
    Long id,

    @Schema(description = "Alias visible para el usuario", example = "Nómina")
    String alias,

    @Schema(description = "Saldo actual", example = "12000.00")
    BigDecimal saldo,

    @Schema(description = "Estatus de la cuenta", example = "ACTIVA")
    CuentaStatus status
) {}