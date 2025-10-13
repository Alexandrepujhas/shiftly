package com.shiftly.ai.dto;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * DTO para resposta de predição
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PredictionResponse {
    
    private String userId;
    private String predictionId;
    private LocalDateTime predictionDate;
    private String predictionType;
    private Double confidence;
    private Object predictedValue;
    private List<Object> alternatives;
    private Map<String, Object> metadata;
    private String status;
}

