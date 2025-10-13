package com.shiftly.api.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.*;

@RestController
@RequestMapping("/api/v1/users")
@CrossOrigin(origins = "*")
public class UserController {
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllUsers(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        List<Map<String, Object>> users = new ArrayList<>();
        
        // Dados simulados
        String[] names = {"João Silva", "Maria Santos", "Pedro Costa", "Ana Oliveira", "Carlos Souza"};
        String[] roles = {"ADMIN", "EMPLOYEE", "MANAGER", "EMPLOYEE", "EMPLOYEE"};
        
        for (int i = 0; i < names.length; i++) {
            Map<String, Object> user = new HashMap<>();
            user.put("id", String.valueOf(i + 1));
            user.put("name", names[i]);
            user.put("email", names[i].toLowerCase().replace(" ", ".") + "@shiftly.com");
            user.put("role", roles[i]);
            user.put("active", true);
            user.put("department", i % 2 == 0 ? "TI" : "RH");
            users.add(user);
        }
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", users);
        response.put("total", users.size());
        response.put("page", page);
        response.put("size", size);
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getUserById(@PathVariable String id) {
        Map<String, Object> user = new HashMap<>();
        user.put("id", id);
        user.put("name", "João Silva");
        user.put("email", "joao.silva@shiftly.com");
        user.put("role", "ADMIN");
        user.put("active", true);
        user.put("department", "TI");
        user.put("phone", "(11) 98765-4321");
        user.put("address", Map.of(
            "street", "Rua das Flores, 123",
            "city", "São Paulo",
            "state", "SP",
            "zipCode", "01234-567"
        ));
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", user);
        
        return ResponseEntity.ok(response);
    }
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> createUser(@RequestBody Map<String, Object> request) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Usuário criado com sucesso!");
        response.put("userId", "USER-" + System.currentTimeMillis());
        response.put("data", request);
        
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateUser(
            @PathVariable String id,
            @RequestBody Map<String, Object> request) {
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Usuário atualizado com sucesso!");
        response.put("userId", id);
        response.put("data", request);
        
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteUser(@PathVariable String id) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Usuário excluído com sucesso!");
        response.put("userId", id);
        
        return ResponseEntity.ok(response);
    }
}






