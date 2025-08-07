package com.example.addition;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for AdditionService using simple unit testing
 * @deprecated Using older testing patterns without Spring context
 */
@Deprecated
public class AdditionServiceTest {
    
    private AdditionService additionService;
    
    /**
     * @deprecated Using manual instantiation instead of @Autowired
     */
    @BeforeEach
    @Deprecated
    void setUp() {
        additionService = new AdditionService();
    }
    
    /**
     * @deprecated Using older test naming conventions
     */
    @Test
    @Deprecated
    void testAddTwoBigDecimals() {
        // Given
        BigDecimal a = new BigDecimal("10.5");
        BigDecimal b = new BigDecimal("5.3");
        BigDecimal expected = new BigDecimal("15.8");
        
        // When
        BigDecimal result = additionService.add(a, b);
        
        // Then
        assertEquals(0, expected.compareTo(result));
    }
    
    /**
     * @deprecated Using older test patterns
     */
    @Test
    @Deprecated
    void testAddWithNullValues() {
        // Test null first operand
        assertThrows(IllegalArgumentException.class, () -> {
            additionService.add(null, BigDecimal.ONE);
        });
        
        // Test null second operand
        assertThrows(IllegalArgumentException.class, () -> {
            additionService.add(BigDecimal.ONE, null);
        });
    }
    
    /**
     * @deprecated Testing deprecated double method
     */
    @Test
    @Deprecated
    void testDeprecatedDoubleAddition() {
        double result = additionService.add(2.5, 3.7);
        assertEquals(6.2, result, 0.001);
    }
    
    /**
     * @deprecated Testing multiple number addition
     */
    @Test
    @Deprecated
    void testAddMultipleNumbers() {
        BigDecimal[] numbers = {
            new BigDecimal("1.0"),
            new BigDecimal("2.0"),
            new BigDecimal("3.0")
        };
        
        BigDecimal result = additionService.addMultiple(numbers);
        assertEquals(0, new BigDecimal("6.0").compareTo(result));
    }
    
    /**
     * @deprecated Testing edge cases with old patterns
     */
    @Test
    @Deprecated
    void testAddMultipleWithNullArray() {
        BigDecimal result = additionService.addMultiple((BigDecimal[]) null);
        assertEquals(0, BigDecimal.ZERO.compareTo(result));
    }
}