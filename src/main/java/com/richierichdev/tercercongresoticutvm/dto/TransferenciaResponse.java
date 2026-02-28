package com.richierichdev.tercercongresoticutvm.dto;


import java.math.BigDecimal;
import java.time.OffsetDateTime;

import com.richierichdev.tercercongresoticutvm.model.TransferenciaStatus;

import io.swagger.v3.oas.annotations.media.Schema;


@Schema(name = "TransferenciaResponse", description = "Representación de una transferencia bancaria.")
public record TransferenciaResponse(

    @Schema(description = "ID de la transferencia", example = "1")
    Long id,

    @Schema(description = "Cuenta origen", example = "1")
    Long cuentaOrigenId,

    @Schema(description = "Cuenta destino", example = "2")
    Long cuentaDestinoId,

    @Schema(description = "Monto transferido", example = "250.00")
    BigDecimal monto,

    @Schema(description = "Concepto", example = "Pago de servicios")
    String concepto,

    @Schema(description = "Estatus de la transferencia", example = "SOLICITADA")
    TransferenciaStatus estatus,

    @Schema(description = "Motivo de rechazo (si aplica)", example = "Saldo insuficiente", nullable = true)
    String motivoRechazo,

    @Schema(description = "Fecha de creación", example = "2026-02-28T12:00:00-06:00")
    OffsetDateTime fechaCreacion,

    @Schema(description = "Fecha de decisión (autorización o rechazo)", example = "2026-02-28T12:02:00-06:00", nullable = true)
    OffsetDateTime fechaDecision
) {}