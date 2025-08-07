package com.example.calculator.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;

/**
 * DTO for calculation requests using deprecated patterns
 * @deprecated Using older DTO patterns without validation annotations
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Deprecated
public class CalculationRequest {
    
    private BigDecimal firstOperand;
    private BigDecimal secondOperand;
    private String operation;
    private String userSession;
    
    /**
     * @deprecated Manual validation instead of using Bean Validation
     */
    @Deprecated
    public boolean isValid() {
        return firstOperand != null && 
               secondOperand != null && 
               operation != null && 
               !operation.trim().isEmpty();
    }
}