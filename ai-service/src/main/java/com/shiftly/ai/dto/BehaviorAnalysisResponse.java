package com.shiftly.ai.dto;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * DTO para resposta de análise de comportamento
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BehaviorAnalysisResponse {
    
    private String userId;
    private String analysisId;
    private LocalDateTime analysisDate;
    private String status;
    private Double confidence;
    private List<String> patterns;
    private Map<String, Object> insights;
    private List<String> recommendations;
    private String riskLevel;
}

