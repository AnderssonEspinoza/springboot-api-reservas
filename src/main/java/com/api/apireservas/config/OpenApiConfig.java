package com.api.apireservas.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "API de Reservas - Cafetería",
                version = "1.0",
                description = "API REST para gestión de reservas con roles admin y cliente"
        )
)
public class OpenApiConfig {
}
