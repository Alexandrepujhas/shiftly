package com.shiftly.test;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class TestServiceApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(TestServiceApplication.class, args);
    }
    
    @GetMapping("/")
    public String home() {
        return "🚀 Shiftly Pro - Sistema de Ponto Inteligente funcionando! 🎉";
    }
    
    @GetMapping("/health")
    public String health() {
        return "✅ Serviço funcionando perfeitamente!";
    }
}
