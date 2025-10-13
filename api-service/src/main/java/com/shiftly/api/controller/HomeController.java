package com.shiftly.api.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.Map;
import java.util.HashMap;

@RestController
@CrossOrigin(origins = "*")
public class HomeController {
    
    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> home() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "🚀 Shiftly Pro - Sistema de Ponto Inteligente funcionando! 🎉");
        response.put("version", "1.0.0");
        response.put("status", "ONLINE");
        response.put("endpoints", Map.of(
            "auth", "/api/v1/auth",
            "timesheet", "/api/v1/timesheet",
            "docs", "/swagger-ui.html"
        ));
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("timestamp", System.currentTimeMillis());
        response.put("services", Map.of(
            "database", "UP",
            "redis", "UP",
            "api", "UP"
        ));
        return ResponseEntity.ok(response);
    }
}
