package com.example.value;

import org.apache.commons.math3.stat.StatUtils;
import org.apache.commons.math3.util.CombinatoricsUtils;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Utility class providing advanced mathematical operations on Value objects.
 * This class demonstrates complex operations that can be performed on Value instances.
 */
public final class ValueOperations {
    
    private static final MathContext MATH_CONTEXT = new MathContext(34, RoundingMode.HALF_UP);
    
    private ValueOperations() {
        // Utility class
    }
    
    // Batch operations
    public static Value sum(Collection<Value> values) {
        if (values.isEmpty()) {
            return Value.of(BigDecimal.ZERO);
        }
        
        return values.stream()
                .reduce(Value::add)
                .orElse(Value.of(BigDecimal.ZERO));
    }
    
    public static Value product(Collection<Value> values) {
        if (values.isEmpty()) {
            return Value.of(BigDecimal.ONE);
        }
        
        return values.stream()
                .reduce(Value::multiply)
                .orElse(Value.of(BigDecimal.ONE));
    }
    
    public static Value average(Collection<Value> values) {
        if (values.isEmpty()) {
            throw new IllegalArgumentException("Cannot calculate average of empty collection");
        }
        
        Value sum = sum(values);
        Value count = Value.of(values.size());
        return sum.divide(count);
    }
    
    public static Value min(Collection<Value> values) {
        return values.stream()
                .min(Value::compareTo)
                .orElseThrow(() -> new IllegalArgumentException("Cannot find minimum of empty collection"));
    }
    
    public static Value max(Collection<Value> values) {
        return values.stream()
                .max(Value::compareTo)
                .orElseThrow(() -> new IllegalArgumentException("Cannot find maximum of empty collection"));
    }
    
    // Statistical operations using Apache Commons Math
    public static Value median(Collection<Value> values) {
        if (values.isEmpty()) {
            throw new IllegalArgumentException("Cannot calculate median of empty collection");
        }
        
        double[] doubleValues = values.stream()
                .mapToDouble(Value::asDouble)
                .toArray();
        
        double median = StatUtils.percentile(doubleValues, 50.0);
        return Value.of(median);
    }
    
    public static Value standardDeviation(Collection<Value> values) {
        if (values.size() < 2) {
            throw new IllegalArgumentException("Need at least 2 values for standard deviation");
        }
        
        double[] doubleValues = values.stream()
                .mapToDouble(Value::asDouble)
                .toArray();
        
        double mean = StatUtils.mean(doubleValues);
        double variance = StatUtils.variance(doubleValues, mean);
        double stdDev = Math.sqrt(variance);
        
        return Value.of(stdDev);
    }
    
    public static Value variance(Collection<Value> values) {
        if (values.size() < 2) {
            throw new IllegalArgumentException("Need at least 2 values for variance");
        }
        
        double[] doubleValues = values.stream()
                .mapToDouble(Value::asDouble)
                .toArray();
        
        double variance = StatUtils.variance(doubleValues);
        return Value.of(variance);
    }
    
    // Mathematical functions
    public static Value sqrt(Value value) {
        if (value.isNegative()) {
            throw new ArithmeticException("Cannot calculate square root of negative number");
        }
        
        double result = Math.sqrt(value.asDouble());
        return Value.of(result).withMetadata(
                value.getMetadata().with("operation", "sqrt"));
    }
    
    public static Value logarithm(Value value, Value base) {
        if (value.isNegative() || value.isZero()) {
            throw new ArithmeticException("Logarithm undefined for non-positive numbers");
        }
        if (base.isNegative() || base.isZero() || base.getAmount().compareTo(BigDecimal.ONE) == 0) {
            throw new ArithmeticException("Invalid logarithm base");
        }
        
        double result = Math.log(value.asDouble()) / Math.log(base.asDouble());
        return Value.of(result).withMetadata(
                value.getMetadata().merge(base.getMetadata()).with("operation", "log"));
    }
    
    public static Value naturalLog(Value value) {
        return logarithm(value, Value.of(Math.E));
    }
    
    public static Value log10(Value value) {
        return logarithm(value, Value.of(10));
    }
    
    // Trigonometric functions
    public static Value sin(Value value) {
        double result = Math.sin(value.asDouble());
        return Value.of(result).withMetadata(
                value.getMetadata().with("operation", "sin"));
    }
    
    public static Value cos(Value value) {
        double result = Math.cos(value.asDouble());
        return Value.of(result).withMetadata(
                value.getMetadata().with("operation", "cos"));
    }
    
    public static Value tan(Value value) {
        double result = Math.tan(value.asDouble());
        return Value.of(result).withMetadata(
                value.getMetadata().with("operation", "tan"));
    }
    
    // Combinatorics
    public static Value factorial(Value value) {
        if (value.isNegative() || value.asDouble() != value.asInt()) {
            throw new ArithmeticException("Factorial only defined for non-negative integers");
        }
        
        int n = value.asInt();
        if (n > 170) { // Prevent overflow
            throw new ArithmeticException("Factorial too large");
        }
        
        long result = CombinatoricsUtils.factorial(n);
        return Value.of(result).withMetadata(
                value.getMetadata().with("operation", "factorial"));
    }
    
    public static Value combination(Value n, Value r) {
        if (n.isNegative() || r.isNegative() || 
            n.asDouble() != n.asInt() || r.asDouble() != r.asInt()) {
            throw new ArithmeticException("Combination only defined for non-negative integers");
        }
        
        int nInt = n.asInt();
        int rInt = r.asInt();
        
        if (rInt > nInt) {
            throw new ArithmeticException("r cannot be greater than n in combination");
        }
        
        long result = CombinatoricsUtils.binomialCoefficient(nInt, rInt);
        return Value.of(result).withMetadata(
                n.getMetadata().merge(r.getMetadata()).with("operation", "combination"));
    }
    
    // Complex operations that create operation chains
    public static Value compound(Value principal, Value rate, Value time, Value frequency) {
        // A = P(1 + r/n)^(nt)
        Value ratePerCompound = rate.divide(frequency);
        Value onePerRate = Value.of(BigDecimal.ONE).add(ratePerCompound);
        Value exponent = frequency.multiply(time);
        Value compoundFactor = onePerRate.power(exponent);
        
        return principal.multiply(compoundFactor).withMetadata(
                ValueMetadata.builder()
                        .put("operation", "compound_interest")
                        .put("principal", principal.getAmount())
                        .put("rate", rate.getAmount())
                        .put("time", time.getAmount())
                        .put("frequency", frequency.getAmount())
                        .build());
    }
    
    // Value creation with operation tracking
    public static Value createCalculationResult(BigDecimal result, String operation, Value... operands) {
        ValueMetadata.Builder metadataBuilder = ValueMetadata.builder()
                .put("operation", operation)
                .put("operand_count", operands.length);
        
        for (int i = 0; i < operands.length; i++) {
            metadataBuilder.put("operand_" + i, operands[i].getAmount());
        }
        
        return Value.withMetadata(result, metadataBuilder.build());
    }
}