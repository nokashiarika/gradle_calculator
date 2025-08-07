package com.example.calculator.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entity to store calculation history using deprecated Hibernate patterns
 * @deprecated Using older Hibernate annotations and patterns
 */
@Entity
@Table(name = "calculation_history")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Deprecated
public class CalculationHistory {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "operation_type", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private OperationType operationType;
    
    @Column(name = "first_operand", precision = 19, scale = 2)
    private BigDecimal firstOperand;
    
    @Column(name = "second_operand", precision = 19, scale = 2)
    private BigDecimal secondOperand;
    
    @Column(name = "result", precision = 19, scale = 2)
    private BigDecimal result;
    
    @Column(name = "calculation_time")
    private LocalDateTime calculationTime;
    
    @Column(name = "user_session", length = 100)
    private String userSession;
    
    @PrePersist
    protected void onCreate() {
        calculationTime = LocalDateTime.now();
    }
    
    /**
     * @deprecated Using older enum pattern
     */
    @Deprecated
    public enum OperationType {
        ADDITION, 
        SUBTRACTION, 
        MULTIPLICATION, 
        DIVISION
    }
}