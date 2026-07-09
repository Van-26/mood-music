package com.moodmusic.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()

            // API info to display in Swagger UI
            .info(new Info()
                .title("Mood Music SaaS API")
                .version("1.0")
                .description(
                    "Behavior-driven music recommendation backend using Spring Boot, JWT Authentication, and PostgreSQL."
                ))
        
            // Tell Swagger that endpoints use JWT Authentication
            .addSecurityItem(
                new SecurityRequirement()
                    .addList("Bearer Authentication")   
            )

            // Define the JWT authentication method
            .components(
                new  Components()
                    .addSecuritySchemes(
                        "Bearer Authentication",
                        new SecurityScheme()
                            .name("Bearer Authentication")
                            .type(SecurityScheme.Type.HTTP)
                            .scheme("bearer")
                            .bearerFormat("JWT")
                )   
            );
    }
}
