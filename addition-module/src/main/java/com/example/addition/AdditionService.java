package com.example.addition;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
 * Addition service using deprecated patterns for Java 8 compatibility
 * @deprecated This service uses older Spring Boot patterns
 */
@Service
@Slf4j
@Deprecated
public class AdditionService {
    
    /**
     * Adds two BigDecimal numbers
     * @param a first number
     * @param b second number
     * @return sum of a and b
     */
    public BigDecimal add(BigDecimal a, BigDecimal b) {
        log.info("Adding {} + {}", a, b);
        
        if (a == null || b == null) {
            throw new IllegalArgumentException("Numbers cannot be null");
        }
        
        BigDecimal result = a.add(b);
        log.info("Result: {}", result);
        
        return result;
    }
    
    /**
     * Adds two double numbers (legacy method)
     * @deprecated Use BigDecimal version instead
     */
    @Deprecated
    public double add(double a, double b) {
        log.warn("Using deprecated double addition method");
        return a + b;
    }
    
    /**
     * Adds multiple numbers
     */
    public BigDecimal addMultiple(BigDecimal... numbers) {
        if (numbers == null || numbers.length == 0) {
            return BigDecimal.ZERO;
        }
        
        BigDecimal result = BigDecimal.ZERO;
        for (BigDecimal number : numbers) {
            if (number != null) {
                result = result.add(number);
            }
        }
        
        return result;
    }
}