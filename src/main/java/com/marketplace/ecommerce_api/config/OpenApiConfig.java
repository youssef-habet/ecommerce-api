package com.marketplace.ecommerce_api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("E-Commerce API - INPT Project")
                        .version("1.0")
                        .description("Documentation complète de l'API Marketplace avec Pagination, i18n, et HATEOAS.")
                        .contact(new Contact()
                                .name("Chemsdine Talbi")
                                .email("votre.email@inpt.ac.ma")));
    }
}