package com.shiftly.api.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/v1/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        String password = request.get("password");
        
        Map<String, Object> response = new HashMap<>();
        
        // Simulação de login (em produção seria real)
        if ("admin@shiftly.com".equals(email) && "admin123".equals(password)) {
            response.put("success", true);
            response.put("message", "Login realizado com sucesso!");
            response.put("token", "jwt-token-simulado-12345");
            response.put("user", Map.of(
                "id", "1",
                "name", "Administrador",
                "email", "admin@shiftly.com",
                "role", "ADMIN"
            ));
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "Email ou senha inválidos!");
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Usuário cadastrado com sucesso!");
        response.put("userId", "123");
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/me")
    public ResponseEntity<Map<String, Object>> getCurrentUser() {
        Map<String, Object> response = new HashMap<>();
        response.put("id", "1");
        response.put("name", "Administrador");
        response.put("email", "admin@shiftly.com");
        response.put("role", "ADMIN");
        return ResponseEntity.ok(response);
    }
}
