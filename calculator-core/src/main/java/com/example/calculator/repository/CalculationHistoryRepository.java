package com.example.calculator.repository;

import com.example.calculator.entity.CalculationHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository for calculation history using deprecated Spring Data patterns
 * @deprecated Using older Spring Data JPA patterns
 */
@Repository
@Deprecated
public interface CalculationHistoryRepository extends JpaRepository<CalculationHistory, Long> {
    
    /**
     * Find calculations by user session
     * @deprecated Using older query method naming
     */
    @Deprecated
    List<CalculationHistory> findByUserSession(String userSession);
    
    /**
     * Find calculations by operation type
     * @deprecated Using older query method naming
     */
    @Deprecated
    List<CalculationHistory> findByOperationType(CalculationHistory.OperationType operationType);
    
    /**
     * Find calculations within date range using older JPQL syntax
     * @deprecated Using older JPQL patterns
     */
    @Query("SELECT c FROM CalculationHistory c WHERE c.calculationTime BETWEEN :startDate AND :endDate ORDER BY c.calculationTime DESC")
    @Deprecated
    List<CalculationHistory> findCalculationsBetweenDates(
            @Param("startDate") LocalDateTime startDate, 
            @Param("endDate") LocalDateTime endDate);
    
    /**
     * Find recent calculations for a user session
     * @deprecated Using older query patterns
     */
    @Query(value = "SELECT * FROM calculation_history WHERE user_session = ?1 ORDER BY calculation_time DESC LIMIT ?2", 
           nativeQuery = true)
    @Deprecated
    List<CalculationHistory> findRecentCalculationsByUserSession(String userSession, int limit);
}