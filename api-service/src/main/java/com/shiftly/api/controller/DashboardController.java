package com.shiftly.api.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.*;

@RestController
@RequestMapping("/api/v1/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {
    
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        Map<String, Object> stats = new HashMap<>();
        
        // Estatísticas gerais
        stats.put("totalEmployees", 150);
        stats.put("activeToday", 120);
        stats.put("onBreak", 15);
        stats.put("absent", 15);
        
        // Horas trabalhadas
        stats.put("totalHoursToday", "950:30:00");
        stats.put("averageHoursPerEmployee", "7:55:00");
        
        // Gráfico de pontos por hora
        List<Map<String, Object>> punchesPerHour = new ArrayList<>();
        for (int hour = 7; hour <= 18; hour++) {
            Map<String, Object> data = new HashMap<>();
            data.put("hour", hour + ":00");
            data.put("punches", (int)(Math.random() * 50) + 10);
            punchesPerHour.add(data);
        }
        stats.put("punchesPerHour", punchesPerHour);
        
        // Departamentos
        List<Map<String, Object>> departments = new ArrayList<>();
        String[] deptNames = {"TI", "RH", "Vendas", "Financeiro", "Operações"};
        for (String dept : deptNames) {
            Map<String, Object> deptData = new HashMap<>();
            deptData.put("name", dept);
            deptData.put("employees", (int)(Math.random() * 30) + 10);
            deptData.put("present", (int)(Math.random() * 25) + 8);
            departments.add(deptData);
        }
        stats.put("departments", departments);
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", stats);
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/recent-activity")
    public ResponseEntity<Map<String, Object>> getRecentActivity() {
        List<Map<String, Object>> activities = new ArrayList<>();
        
        String[] users = {"João Silva", "Maria Santos", "Pedro Costa", "Ana Oliveira"};
        String[] actions = {"check-in", "check-out", "break-start", "break-end"};
        
        for (int i = 0; i < 10; i++) {
            Map<String, Object> activity = new HashMap<>();
            activity.put("id", "ACT-" + i);
            activity.put("user", users[i % users.length]);
            activity.put("action", actions[i % actions.length]);
            activity.put("timestamp", System.currentTimeMillis() - (i * 300000));
            activity.put("location", "São Paulo - SP");
            activities.add(activity);
        }
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", activities);
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/alerts")
    public ResponseEntity<Map<String, Object>> getAlerts() {
        List<Map<String, Object>> alerts = new ArrayList<>();
        
        Map<String, Object> alert1 = new HashMap<>();
        alert1.put("id", "ALERT-1");
        alert1.put("type", "warning");
        alert1.put("message", "3 funcionários com horas extras acima do limite");
        alert1.put("timestamp", System.currentTimeMillis());
        alerts.add(alert1);
        
        Map<String, Object> alert2 = new HashMap<>();
        alert2.put("id", "ALERT-2");
        alert2.put("type", "info");
        alert2.put("message", "Novo funcionário cadastrado: Carlos Souza");
        alert2.put("timestamp", System.currentTimeMillis() - 600000);
        alerts.add(alert2);
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", alerts);
        response.put("total", alerts.size());
        
        return ResponseEntity.ok(response);
    }
}






