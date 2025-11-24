package com.proyecto.docente_hexagonal.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI docenteHexagonalOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Docente Hexagonal")
                        .description("API REST para gestión de docentes usando DDD y Arquitectura Hexagonal")
                        .version("v1.0")
                        .license(new License().name("Uso académico").url("http://example.com")))
                .externalDocs(new ExternalDocumentation()
                        .description("Documentación del proyecto")
                        .url("http://localhost:8080"));
    }
}
