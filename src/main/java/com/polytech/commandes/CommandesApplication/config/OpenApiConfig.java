package com.polytech.commandes.CommandesApplication.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

import java.util.Arrays;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI(Environment environment) {
        return new OpenAPI()
                .info(new Info()
                        .title("API Gestion des Commandes")
                        .description(
                                "Profil actif : " +
                                        Arrays.toString(environment.getActiveProfiles())
                        )
                        .version("1.0"));
    }
}

