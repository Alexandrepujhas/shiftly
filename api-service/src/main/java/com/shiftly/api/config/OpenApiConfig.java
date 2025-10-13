package com.shiftly.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuração do OpenAPI/Swagger para documentação da API
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI apiServiceOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Shiftly Pro - API Service")
                        .description("API principal do sistema de ponto inteligente Shiftly Pro")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Shiftly Team")
                                .email("suporte@shiftly.com.br")
                                .url("https://shiftly.com.br"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")));
    }
}






