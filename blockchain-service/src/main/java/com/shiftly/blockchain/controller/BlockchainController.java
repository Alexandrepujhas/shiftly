package com.shiftly.blockchain.controller;

import com.shiftly.blockchain.service.BlockchainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/blockchain")
public class BlockchainController {
    
    @Autowired
    private BlockchainService blockchainService;
    
    @PostMapping("/record")
    public Map<String, Object> recordData(
            @RequestParam String recordType,
            @RequestParam String data,
            @RequestParam Long userId) {
        return blockchainService.recordData(recordType, data, userId);
    }
    
    @GetMapping("/verify/{recordId}")
    public Map<String, Object> verifyData(@PathVariable String recordId) {
        return blockchainService.verifyData(recordId);
    }
    
    @GetMapping("/history/{recordId}")
    public String getTransactionHistory(@PathVariable String recordId) {
        return blockchainService.getTransactionHistory(recordId);
    }
    
    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of(
            "status", "UP",
            "service", "blockchain-service",
            "timestamp", System.currentTimeMillis()
        );
    }
}




