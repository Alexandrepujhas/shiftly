package com.shiftly.ai.model;

import com.shiftly.shared.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entidade para padrões de comportamento
 */
@Entity
@Table(name = "behavior_patterns")
@Data
@EqualsAndHashCode(callSuper = true)
public class BehaviorPattern extends BaseEntity {
    
    @Column(name = "user_id", nullable = false)
    private String userId;
    
    @Column(name = "pattern_type", nullable = false)
    private String patternType;
    
    @Column(name = "confidence_score")
    private Double confidenceScore;
    
    @Column(name = "pattern_data", columnDefinition = "TEXT")
    private String patternData;
    
    @Column(name = "detected_at", nullable = false)
    private LocalDateTime detectedAt;
    
    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;
    
    @Column(name = "metadata", columnDefinition = "TEXT")
    private String metadata;
}

