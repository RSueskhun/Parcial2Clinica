package com.example.Parcial2Clinica.Config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(
        title = "API Parcial 2 Veterinaria",
        version = "1.0",
        description = "Documentación de la API de la Clínica Veterinaria - Parcial 2"
))
public class SwaggerConfig {
}
