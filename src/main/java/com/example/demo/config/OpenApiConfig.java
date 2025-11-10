package com.example.demo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI apiInfo() {
        return new OpenAPI().info(new Info()
                .title("API de Libros")
                .description("Ejemplo educativo con Spring Boot 3.5 y Java 21")
                .version("v1.0")
                .contact(new Contact().name("Equipo Docente").email("docente@ejemplo.com")));
    }
}
