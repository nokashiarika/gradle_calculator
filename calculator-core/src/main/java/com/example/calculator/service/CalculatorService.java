package com.example.calculator.service;

import com.example.addition.AdditionService;
import com.example.subtraction.SubtractionService;
import com.example.calculator.dto.CalculationRequest;
import com.example.calculator.dto.CalculationResponse;
import com.example.calculator.entity.CalculationHistory;
import com.example.calculator.repository.CalculationHistoryRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Main calculator service using deprecated patterns
 * @deprecated Using older Spring patterns and field injection
 */
@Service
@Slf4j
@Deprecated
public class CalculatorService {
    
    // Using deprecated field injection instead of constructor injection
    @Autowired
    @Deprecated
    private AdditionService additionService;
    
    @Autowired
    @Deprecated
    private SubtractionService subtractionService;
    
    @Autowired
    @Deprecated
    private CalculationHistoryRepository historyRepository;
    
    /**
     * Perform calculation based on request
     * @deprecated Using older service patterns
     */
    @Transactional
    @Deprecated
    public CalculationResponse calculate(CalculationRequest request) {
        log.info("Processing calculation request: {}", request);
        
        try {
            // Manual validation instead of using Bean Validation
            if (!request.isValid()) {
                return CalculationResponse.error("Invalid calculation request");
            }
            
            BigDecimal result;
            CalculationHistory.OperationType operationType;
            
            // Using old-style string comparison
            if ("add".equalsIgnoreCase(request.getOperation()) || 
                "addition".equalsIgnoreCase(request.getOperation())) {
                result = additionService.add(request.getFirstOperand(), request.getSecondOperand());
                operationType = CalculationHistory.OperationType.ADDITION;
            } else if ("subtract".equalsIgnoreCase(request.getOperation()) || 
                      "subtraction".equalsIgnoreCase(request.getOperation())) {
                result = subtractionService.subtract(request.getFirstOperand(), request.getSecondOperand());
                operationType = CalculationHistory.OperationType.SUBTRACTION;
            } else {
                return CalculationResponse.error("Unsupported operation: " + request.getOperation());
            }
            
            // Save to database using deprecated builder pattern
            CalculationHistory history = CalculationHistory.builder()
                    .operationType(operationType)
                    .firstOperand(request.getFirstOperand())
                    .secondOperand(request.getSecondOperand())
                    .result(result)
                    .userSession(request.getUserSession())
                    .build();
            
            history = historyRepository.save(history);
            
            return CalculationResponse.success(
                    history.getId(),
                    request.getFirstOperand(),
                    request.getSecondOperand(),
                    request.getOperation(),
                    result,
                    history.getCalculationTime()
            );
            
        } catch (Exception e) {
            log.error("Error processing calculation", e);
            return CalculationResponse.error("Calculation failed: " + e.getMessage());
        }
    }
    
    /**
     * Get calculation history for user
     * @deprecated Using older service patterns
     */
    @Deprecated
    public List<CalculationResponse> getCalculationHistory(String userSession, int limit) {
        List<CalculationHistory> history = historyRepository.findRecentCalculationsByUserSession(userSession, limit);
        
        // Using older stream patterns
        return history.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Convert entity to response DTO
     * @deprecated Manual mapping instead of using MapStruct
     */
    @Deprecated
    private CalculationResponse convertToResponse(CalculationHistory history) {
        return CalculationResponse.builder()
                .calculationId(history.getId())
                .firstOperand(history.getFirstOperand())
                .secondOperand(history.getSecondOperand())
                .operation(history.getOperationType().name().toLowerCase())
                .result(history.getResult())
                .calculationTime(history.getCalculationTime())
                .success(true)
                .build();
    }
}