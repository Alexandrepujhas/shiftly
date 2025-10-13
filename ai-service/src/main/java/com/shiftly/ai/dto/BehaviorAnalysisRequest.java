package com.shiftly.ai.dto;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * DTO para requisição de análise de comportamento
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BehaviorAnalysisRequest {
    
    private String userId;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private List<String> metrics;
    private Map<String, Object> parameters;
    private String analysisType;
    private Integer threshold;
}

