package com.example.subtraction;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
 * Subtraction service using deprecated patterns for Java 8 compatibility
 * @deprecated This service uses older Spring Boot patterns
 */
@Service
@Slf4j
@Deprecated
public class SubtractionService {
    
    /**
     * Subtracts second number from first number
     * @param a first number (minuend)
     * @param b second number (subtrahend)
     * @return difference of a - b
     */
    public BigDecimal subtract(BigDecimal a, BigDecimal b) {
        log.info("Subtracting {} - {}", a, b);
        
        if (a == null || b == null) {
            throw new IllegalArgumentException("Numbers cannot be null");
        }
        
        BigDecimal result = a.subtract(b);
        log.info("Result: {}", result);
        
        return result;
    }
    
    /**
     * Subtracts two double numbers (legacy method)
     * @deprecated Use BigDecimal version instead
     */
    @Deprecated
    public double subtract(double a, double b) {
        log.warn("Using deprecated double subtraction method");
        return a - b;
    }
    
    /**
     * Subtracts multiple numbers from the first number
     */
    public BigDecimal subtractMultiple(BigDecimal base, BigDecimal... numbersToSubtract) {
        if (base == null) {
            throw new IllegalArgumentException("Base number cannot be null");
        }
        
        if (numbersToSubtract == null || numbersToSubtract.length == 0) {
            return base;
        }
        
        BigDecimal result = base;
        for (BigDecimal number : numbersToSubtract) {
            if (number != null) {
                result = result.subtract(number);
            }
        }
        
        return result;
    }
}