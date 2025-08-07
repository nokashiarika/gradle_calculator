package com.example.addition;

import com.example.value.Value;
import com.example.value.ValueMetadata;
import com.example.value.ValueOperations;
import com.example.validation.ValidationResult;
import com.example.validation.ValueValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Advanced addition service that works with Value objects.
 * Demonstrates complex module dependencies and Value-based calculations.
 */
@Service
public class ValueAdditionService {
    
    private static final Logger logger = LoggerFactory.getLogger(ValueAdditionService.class);
    private final ValueValidator validator;
    
    public ValueAdditionService() {
        this.validator = new ValueValidator();
    }
    
    /**
     * Add two Value objects with full validation and metadata tracking
     */
    public Value add(Value a, Value b) {
        logger.debug("Adding values: {} + {}", a, b);
        
        // Validate inputs
        ValidationResult validation = validator.validateOperation("add", a, b);
        if (!validation.isValid()) {
            throw new IllegalArgumentException("Validation failed: " + validation.getFirstErrorMessage());
        }
        
        // Perform addition with metadata tracking
        Value result = a.add(b);
        
        // Enhance metadata
        ValueMetadata enhancedMetadata = result.getMetadata()
                .with("operation", "addition")
                .with("operand_count", 2)
                .with("source_module", "addition-module")
                .with("service_class", "ValueAdditionService");
        
        Value finalResult = result.withMetadata(enhancedMetadata);
        
        logger.info("Addition completed: {} + {} = {}", a.getAmount(), b.getAmount(), finalResult.getAmount());
        return finalResult;
    }
    
    /**
     * Add multiple Value objects
     */
    public Value addMultiple(Collection<Value> values) {
        logger.debug("Adding {} values", values.size());
        
        // Validate batch
        ValidationResult validation = validator.validateBatch(values);
        if (!validation.isValid()) {
            throw new IllegalArgumentException("Batch validation failed: " + validation.getFirstErrorMessage());
        }
        
        // Use ValueOperations for complex batch addition
        Value result = ValueOperations.sum(values);
        
        // Add comprehensive metadata
        ValueMetadata metadata = ValueMetadata.builder()
                .put("operation", "batch_addition")
                .put("operand_count", values.size())
                .put("source_module", "addition-module")
                .put("service_class", "ValueAdditionService")
                .put("batch_size", values.size())
                .put("input_units", values.stream().map(Value::getUnit).distinct().collect(Collectors.toList()))
                .build();
        
        Value finalResult = result.withMetadata(metadata);
        
        logger.info("Batch addition completed: {} values = {}", values.size(), finalResult.getAmount());
        return finalResult;
    }
    
    /**
     * Weighted addition - multiply each value by its weight then sum
     */
    public Value weightedAddition(List<Value> values, List<Value> weights) {
        if (values.size() != weights.size()) {
            throw new IllegalArgumentException("Values and weights must have same size");
        }
        
        logger.debug("Performing weighted addition with {} value-weight pairs", values.size());
        
        // Validate all inputs
        for (int i = 0; i < values.size(); i++) {
            ValidationResult validation = validator.validateOperation("multiply", values.get(i), weights.get(i));
            if (!validation.isValid()) {
                throw new IllegalArgumentException("Validation failed for pair " + i + ": " + validation.getFirstErrorMessage());
            }
        }
        
        // Calculate weighted values
        List<Value> weightedValues = IntStream.range(0, values.size())
                .mapToObj(i -> values.get(i).multiply(weights.get(i)))
                .collect(Collectors.toList());
        
        // Sum the weighted values
        Value result = ValueOperations.sum(weightedValues);
        
        // Add metadata about the weighting
        ValueMetadata metadata = ValueMetadata.builder()
                .put("operation", "weighted_addition")
                .put("operand_count", values.size())
                .put("source_module", "addition-module")
                .put("service_class", "ValueAdditionService")
                .put("weighted", true)
                .put("weights_applied", weights.size())
                .build();
        
        return result.withMetadata(metadata);
    }
    
    /**
     * Cumulative addition - returns array of cumulative sums
     */
    public List<Value> cumulativeAddition(List<Value> values) {
        logger.debug("Performing cumulative addition on {} values", values.size());
        
        if (values.isEmpty()) {
            return Collections.emptyList();
        }
        
        // Validate batch
        ValidationResult validation = validator.validateBatch(values);
        if (!validation.isValid()) {
            throw new IllegalArgumentException("Validation failed: " + validation.getFirstErrorMessage());
        }
        
        List<Value> cumulative = new ArrayList<>();
        Value running = values.get(0);
        cumulative.add(running.withMetadata(
                running.getMetadata().with("cumulative_index", 0)));
        
        for (int i = 1; i < values.size(); i++) {
            running = running.add(values.get(i));
            cumulative.add(running.withMetadata(
                    running.getMetadata()
                            .with("cumulative_index", i)
                            .with("operation", "cumulative_addition")));
        }
        
        return cumulative;
    }
    
    /**
     * Moving average addition - adds values in sliding windows
     */
    public List<Value> movingSum(List<Value> values, int windowSize) {
        if (windowSize <= 0 || windowSize > values.size()) {
            throw new IllegalArgumentException("Invalid window size: " + windowSize);
        }
        
        logger.debug("Computing moving sum with window size {} on {} values", windowSize, values.size());
        
        List<Value> movingSums = new ArrayList<>();
        
        for (int i = 0; i <= values.size() - windowSize; i++) {
            List<Value> window = values.subList(i, i + windowSize);
            Value windowSum = ValueOperations.sum(window);
            
            ValueMetadata metadata = ValueMetadata.builder()
                    .put("operation", "moving_sum")
                    .put("window_size", windowSize)
                    .put("window_start", i)
                    .put("window_end", i + windowSize - 1)
                    .put("source_module", "addition-module")
                    .build();
            
            movingSums.add(windowSum.withMetadata(metadata));
        }
        
        return movingSums;
    }
    
    /**
     * Matrix addition - treats values as matrix elements
     */
    public Value[][] matrixAddition(Value[][] matrix1, Value[][] matrix2) {
        if (matrix1.length != matrix2.length || matrix1[0].length != matrix2[0].length) {
            throw new IllegalArgumentException("Matrices must have same dimensions");
        }
        
        logger.debug("Performing matrix addition: {}x{} matrices", matrix1.length, matrix1[0].length);
        
        int rows = matrix1.length;
        int cols = matrix1[0].length;
        Value[][] result = new Value[rows][cols];
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = matrix1[i][j].add(matrix2[i][j]).withMetadata(
                        ValueMetadata.builder()
                                .put("operation", "matrix_addition")
                                .put("matrix_position", String.format("[%d,%d]", i, j))
                                .put("source_module", "addition-module")
                                .build());
            }
        }
        
        return result;
    }
    
    /**
     * Complex addition with error handling and rollback capabilities
     */
    public Value safeAdd(Value a, Value b) {
        try {
            return add(a, b);
        } catch (Exception e) {
            logger.error("Addition failed, returning safe fallback", e);
            
            // Return a safe fallback value with error metadata
            return Value.of(BigDecimal.ZERO).withMetadata(
                    ValueMetadata.builder()
                            .put("operation", "safe_addition")
                            .put("error_occurred", true)
                            .put("error_message", e.getMessage())
                            .put("fallback_value", true)
                            .build());
        }
    }
}