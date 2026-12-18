package com.diet.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI dietApiOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("Diet API")
                .version("v1")
                .description("User registration and authentication API (Spring Boot, PostgreSQL, BCrypt).")
                .license(new License().name("MIT")));
    }
}
