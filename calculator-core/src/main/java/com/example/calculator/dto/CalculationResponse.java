package com.example.calculator.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO for calculation responses using deprecated patterns
 * @deprecated Using older DTO patterns
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Deprecated
public class CalculationResponse {
    
    private Long calculationId;
    private BigDecimal firstOperand;
    private BigDecimal secondOperand;
    private String operation;
    private BigDecimal result;
    private LocalDateTime calculationTime;
    private boolean success;
    private String errorMessage;
    
    /**
     * Factory method for successful calculation
     * @deprecated Using factory pattern instead of builder
     */
    @Deprecated
    public static CalculationResponse success(Long id, BigDecimal first, BigDecimal second, 
                                            String operation, BigDecimal result, LocalDateTime time) {
        return CalculationResponse.builder()
                .calculationId(id)
                .firstOperand(first)
                .secondOperand(second)
                .operation(operation)
                .result(result)
                .calculationTime(time)
                .success(true)
                .build();
    }
    
    /**
     * Factory method for failed calculation
     * @deprecated Using factory pattern instead of builder
     */
    @Deprecated
    public static CalculationResponse error(String errorMessage) {
        return CalculationResponse.builder()
                .success(false)
                .errorMessage(errorMessage)
                .calculationTime(LocalDateTime.now())
                .build();
    }
}