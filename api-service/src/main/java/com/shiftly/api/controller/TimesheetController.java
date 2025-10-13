package com.shiftly.api.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RestController
@RequestMapping("/api/v1/timesheet")
@CrossOrigin(origins = "*")
public class TimesheetController {
    
    @PostMapping("/punch")
    public ResponseEntity<Map<String, Object>> punch(@RequestBody Map<String, Object> request) {
        String punchType = (String) request.get("punchType");
        Map<String, Object> location = (Map<String, Object>) request.get("location");
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Ponto registrado com sucesso!");
        response.put("punchId", "PUNCH-" + System.currentTimeMillis());
        response.put("punchType", punchType);
        response.put("timestamp", LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        response.put("location", location);
        response.put("status", "APPROVED");
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/history")
    public ResponseEntity<Map<String, Object>> getHistory(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        List<Map<String, Object>> punches = new ArrayList<>();
        
        // Simulação de dados
        for (int i = 1; i <= 5; i++) {
            Map<String, Object> punch = new HashMap<>();
            punch.put("id", "PUNCH-" + i);
            punch.put("type", i % 2 == 0 ? "ENTRY" : "EXIT");
            punch.put("timestamp", LocalDateTime.now().minusDays(i).format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            punch.put("status", "APPROVED");
            punch.put("location", Map.of("latitude", -23.5505, "longitude", -46.6333));
            punches.add(punch);
        }
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", punches);
        response.put("total", 5);
        response.put("page", page);
        response.put("size", size);
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/status")
    public ResponseEntity<Map<String, Object>> getStatus() {
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("isWorking", true);
        response.put("currentStatus", "WORKING");
        response.put("workStartTime", LocalDateTime.now().minusHours(2).format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        response.put("totalWorkTime", "02:30:00");
        
        return ResponseEntity.ok(response);
    }
}
