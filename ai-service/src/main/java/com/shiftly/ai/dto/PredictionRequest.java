package com.shiftly.ai.dto;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * DTO para requisição de predição
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PredictionRequest {
    
    private String userId;
    private String predictionType;
    private LocalDateTime targetDate;
    private List<String> features;
    private Map<String, Object> context;
    private Integer horizon;
    private String model;
}

