package com.shiftly.ai.model;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * Repository para padrões de comportamento
 */
@Repository
public interface BehaviorPatternRepository extends JpaRepository<BehaviorPattern, UUID> {
    
    List<BehaviorPattern> findByUserIdAndIsActiveTrue(String userId);
    
    List<BehaviorPattern> findByUserIdAndPatternTypeAndIsActiveTrue(String userId, String patternType);
    
    List<BehaviorPattern> findByUserIdAndDetectedAtBetweenAndIsActiveTrue(
        String userId, LocalDateTime startDate, LocalDateTime endDate);
    
    @Query("SELECT bp FROM BehaviorPattern bp WHERE bp.userId = :userId AND bp.confidenceScore >= :threshold AND bp.isActive = true")
    List<BehaviorPattern> findByUserIdAndConfidenceScoreGreaterThanEqual(
        @Param("userId") String userId, @Param("threshold") Double threshold);
    
    @Query("SELECT bp FROM BehaviorPattern bp WHERE bp.patternType = :patternType AND bp.isActive = true ORDER BY bp.detectedAt DESC")
    List<BehaviorPattern> findRecentPatternsByType(@Param("patternType") String patternType);
}

