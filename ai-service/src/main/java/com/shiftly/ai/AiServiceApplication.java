package com.shiftly.ai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Aplicação principal do serviço de IA
 */
@SpringBootApplication
@EnableJpaAuditing
public class AiServiceApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(AiServiceApplication.class, args);
    }
}