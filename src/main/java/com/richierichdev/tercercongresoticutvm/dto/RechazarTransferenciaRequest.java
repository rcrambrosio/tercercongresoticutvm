package com.richierichdev.tercercongresoticutvm.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;


@Schema(name = "RechazarTransferenciaRequest", description = "Solicitud para rechazar una transferencia.")
public record RechazarTransferenciaRequest(

    @Schema(description = "Motivo del rechazo", example = "Saldo insuficiente")
    @NotBlank(message = "motivo es obligatorio")
    String motivo
) {}