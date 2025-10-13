package com.shiftly.geolocation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Aplicação principal do serviço de geolocalização
 */
@SpringBootApplication
@EnableJpaAuditing
public class GeolocationServiceApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(GeolocationServiceApplication.class, args);
    }
}