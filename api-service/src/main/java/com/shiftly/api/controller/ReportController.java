package com.shiftly.api.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@RestController
@RequestMapping("/api/v1/reports")
@CrossOrigin(origins = "*")
public class ReportController {
    
    @GetMapping("/monthly")
    public ResponseEntity<Map<String, Object>> getMonthlyReport(
            @RequestParam(required = false) String month,
            @RequestParam(required = false) String year) {
        
        Map<String, Object> report = new HashMap<>();
        
        report.put("period", month != null ? month + "/" + year : "10/2025");
        report.put("totalWorkHours", "176:30:00");
        report.put("totalOvertime", "12:45:00");
        report.put("totalAbsences", 3);
        report.put("totalLateArrivals", 2);
        
        // Horas por funcionário
        List<Map<String, Object>> employeeHours = new ArrayList<>();
        String[] names = {"João Silva", "Maria Santos", "Pedro Costa", "Ana Oliveira", "Carlos Souza"};
        
        for (String name : names) {
            Map<String, Object> emp = new HashMap<>();
            emp.put("name", name);
            emp.put("hours", (int)(Math.random() * 40) + 160 + ":00:00");
            emp.put("overtime", (int)(Math.random() * 10) + ":00:00");
            emp.put("absences", (int)(Math.random() * 3));
            employeeHours.add(emp);
        }
        report.put("employeeHours", employeeHours);
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", report);
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/daily")
    public ResponseEntity<Map<String, Object>> getDailyReport(
            @RequestParam(required = false) String date) {
        
        String reportDate = date != null ? date : LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE);
        
        Map<String, Object> report = new HashMap<>();
        report.put("date", reportDate);
        report.put("totalEmployees", 150);
        report.put("present", 145);
        report.put("absent", 5);
        report.put("late", 8);
        report.put("totalHours", "1160:00:00");
        
        // Detalhes por funcionário
        List<Map<String, Object>> details = new ArrayList<>();
        String[] names = {"João Silva", "Maria Santos", "Pedro Costa", "Ana Oliveira"};
        
        for (String name : names) {
            Map<String, Object> detail = new HashMap<>();
            detail.put("name", name);
            detail.put("checkIn", "08:00");
            detail.put("checkOut", "17:00");
            detail.put("totalHours", "08:00:00");
            detail.put("status", "PRESENT");
            details.add(detail);
        }
        report.put("details", details);
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", report);
        
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/export")
    public ResponseEntity<Map<String, Object>> exportReport(@RequestBody Map<String, String> request) {
        String format = request.get("format"); // PDF, EXCEL, CSV
        String type = request.get("type"); // DAILY, MONTHLY, CUSTOM
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Relatório gerado com sucesso!");
        response.put("downloadUrl", "/api/v1/reports/download/" + System.currentTimeMillis() + "." + format.toLowerCase());
        response.put("format", format);
        response.put("type", type);
        
        return ResponseEntity.ok(response);
    }
}






