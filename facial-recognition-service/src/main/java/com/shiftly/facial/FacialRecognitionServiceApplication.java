package com.shiftly.facial;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Aplicação principal do serviço de reconhecimento facial
 */
@SpringBootApplication
@EnableJpaAuditing
public class FacialRecognitionServiceApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(FacialRecognitionServiceApplication.class, args);
    }
}