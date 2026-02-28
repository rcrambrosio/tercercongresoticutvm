package com.richierichdev.tercercongresoticutvm.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "API Bancaria - Transferencias |  3er. CONGRESO DE TECNOLOGÍAS DE LA INFORMACIÓN Y DESARROLLO DE SOFTWARE 2026",
        version = "1.0",
        description = "Demo: solicitud, autorización y rechazo de transferencias con reglas de negocio."
    )
)
public class OpenApiConfig {}