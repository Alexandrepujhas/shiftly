package com.shiftly.simple;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class SimpleApiApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(SimpleApiApplication.class, args);
    }
    
    @GetMapping("/")
    public String home() {
        return "🚀 Shiftly Pro API funcionando! Acesse /swagger-ui.html para ver a documentação! 🎉";
    }
    
    @GetMapping("/health")
    public String health() {
        return "✅ API funcionando perfeitamente!";
    }
}

