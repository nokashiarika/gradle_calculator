package com.example.validation;

import com.example.value.Value;
import com.example.value.ValueType;
import org.apache.commons.lang3.StringUtils;

import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.Validator;
import javax.validation.ValidatorFactory;
import java.math.BigDecimal;
import java.util.*;
import java.util.function.Predicate;
import java.util.regex.Pattern;

/**
 * Comprehensive validator for Value objects and related operations.
 * Provides validation rules that can be shared across all calculator modules.
 */
public class ValueValidator {
    
    private final Validator validator;
    private final Map<String, ValidationRule> customRules;
    
    public ValueValidator() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        this.validator = factory.getValidator();
        this.customRules = new HashMap<>();
        initializeDefaultRules();
    }
    
    private void initializeDefaultRules() {
        // Numeric validation rules
        addRule("positive", value -> value.isPositive(), "Value must be positive");
        addRule("negative", value -> value.isNegative(), "Value must be negative");
        addRule("non_zero", value -> !value.isZero(), "Value cannot be zero");
        addRule("integer", value -> value.asDouble() == value.asInt(), "Value must be an integer");
        addRule("finite", value -> Double.isFinite(value.asDouble()), "Value must be finite");
        
        // Range validation rules
        addRule("percentage", value -> 
            value.asDouble() >= 0.0 && value.asDouble() <= 100.0, 
            "Percentage must be between 0 and 100");
        
        addRule("probability", value -> 
            value.asDouble() >= 0.0 && value.asDouble() <= 1.0, 
            "Probability must be between 0 and 1");
        
        addRule("small_integer", value -> 
            Math.abs(value.asInt()) <= 1000, 
            "Integer must be between -1000 and 1000");
        
        // Unit validation rules
        addRule("currency_unit", value -> 
            Arrays.asList("USD", "EUR", "GBP", "JPY", "CAD").contains(value.getUnit()),
            "Invalid currency unit");
        
        addRule("metric_unit", value -> 
            Arrays.asList("M", "CM", "MM", "KM", "G", "KG", "L", "ML").contains(value.getUnit()),
            "Invalid metric unit");
    }
    
    public void addRule(String name, Predicate<Value> predicate, String message) {
        customRules.put(name, new ValidationRule(predicate, message));
    }
    
    public ValidationResult validate(Value value) {
        ValidationResult.Builder result = ValidationResult.builder();
        
        // JSR-303 validation
        Set<ConstraintViolation<Value>> violations = validator.validate(value);
        for (ConstraintViolation<Value> violation : violations) {
            result.addError(violation.getPropertyPath().toString(), violation.getMessage());
        }
        
        // Custom validation based on metadata
        if (value.getMetadata().containsKey("validation_rules")) {
            @SuppressWarnings("unchecked")
            List<String> rules = (List<String>) value.getMetadata().get("validation_rules").orElse(Collections.emptyList());
            for (String ruleName : rules) {
                validateRule(value, ruleName, result);
            }
        }
        
        // Type-specific validation
        validateByType(value, result);
        
        return result.build();
    }
    
    public ValidationResult validateOperation(String operation, Value... operands) {
        ValidationResult.Builder result = ValidationResult.builder();
        
        // Validate each operand
        for (int i = 0; i < operands.length; i++) {
            ValidationResult operandResult = validate(operands[i]);
            if (!operandResult.isValid()) {
                for (ValidationError error : operandResult.getErrors()) {
                    result.addError("operand[" + i + "]." + error.getField(), error.getMessage());
                }
            }
        }
        
        // Operation-specific validation
        switch (operation.toLowerCase()) {
            case "divide":
                if (operands.length >= 2 && operands[1].isZero()) {
                    result.addError("operand[1]", "Division by zero is not allowed");
                }
                break;
                
            case "sqrt":
                if (operands.length >= 1 && operands[0].isNegative()) {
                    result.addError("operand[0]", "Square root of negative number is not allowed");
                }
                break;
                
            case "log":
                if (operands.length >= 1 && (operands[0].isNegative() || operands[0].isZero())) {
                    result.addError("operand[0]", "Logarithm of non-positive number is not allowed");
                }
                if (operands.length >= 2) {
                    Value base = operands[1];
                    if (base.isNegative() || base.isZero() || base.getAmount().compareTo(BigDecimal.ONE) == 0) {
                        result.addError("operand[1]", "Invalid logarithm base");
                    }
                }
                break;
                
            case "factorial":
                if (operands.length >= 1) {
                    Value n = operands[0];
                    if (n.isNegative() || n.asDouble() != n.asInt()) {
                        result.addError("operand[0]", "Factorial only defined for non-negative integers");
                    }
                    if (n.asInt() > 170) {
                        result.addError("operand[0]", "Factorial input too large (max 170)");
                    }
                }
                break;
                
            case "power":
                if (operands.length >= 2) {
                    Value base = operands[0];
                    Value exponent = operands[1];
                    if (base.isZero() && exponent.isNegative()) {
                        result.addError("operand", "Zero to negative power is undefined");
                    }
                    if (base.isNegative() && exponent.asDouble() != exponent.asInt()) {
                        result.addError("operand", "Negative base with non-integer exponent not supported");
                    }
                }
                break;
        }
        
        // Check operand compatibility
        if (operands.length >= 2) {
            validateCompatibility(operands[0], operands[1], result);
        }
        
        return result.build();
    }
    
    public ValidationResult validateBatch(Collection<Value> values) {
        ValidationResult.Builder result = ValidationResult.builder();
        
        if (values.isEmpty()) {
            result.addError("collection", "Cannot operate on empty collection");
            return result.build();
        }
        
        // Validate each value
        int index = 0;
        for (Value value : values) {
            ValidationResult valueResult = validate(value);
            if (!valueResult.isValid()) {
                for (ValidationError error : valueResult.getErrors()) {
                    result.addError("values[" + index + "]." + error.getField(), error.getMessage());
                }
            }
            index++;
        }
        
        // Check consistency across values
        Value first = values.iterator().next();
        for (Value value : values) {
            if (!first.getUnit().equals(value.getUnit())) {
                result.addError("unit_consistency", 
                    String.format("Inconsistent units: %s and %s", first.getUnit(), value.getUnit()));
                break;
            }
            if (first.getType() != value.getType()) {
                result.addError("type_consistency", 
                    String.format("Inconsistent types: %s and %s", first.getType(), value.getType()));
                break;
            }
        }
        
        return result.build();
    }
    
    private void validateRule(Value value, String ruleName, ValidationResult.Builder result) {
        ValidationRule rule = customRules.get(ruleName);
        if (rule != null) {
            if (!rule.getPredicate().test(value)) {
                result.addError("custom_rule_" + ruleName, rule.getMessage());
            }
        } else {
            result.addWarning("unknown_rule", "Unknown validation rule: " + ruleName);
        }
    }
    
    private void validateByType(Value value, ValidationResult.Builder result) {
        ValueType type = value.getType();
        
        switch (type) {
            case CURRENCY:
                if (!Pattern.matches("[A-Z]{3}", value.getUnit())) {
                    result.addError("currency_unit", "Currency unit must be 3-letter ISO code");
                }
                break;
                
            case PERCENTAGE:
                if (value.asDouble() < 0 || value.asDouble() > 100) {
                    result.addError("percentage_range", "Percentage must be between 0 and 100");
                }
                if (!"PERCENT".equals(value.getUnit())) {
                    result.addError("percentage_unit", "Percentage values must have PERCENT unit");
                }
                break;
                
            case SCIENTIFIC:
                if (Math.abs(value.asDouble()) < 1e-100 || Math.abs(value.asDouble()) > 1e100) {
                    result.addWarning("scientific_range", "Value outside typical scientific range");
                }
                break;
                
            case COMPLEX:
                // For complex numbers, we'd need additional validation
                result.addWarning("complex_validation", "Complex number validation not fully implemented");
                break;
        }
    }
    
    private void validateCompatibility(Value value1, Value value2, ValidationResult.Builder result) {
        if (!value1.getUnit().equals(value2.getUnit())) {
            result.addError("unit_compatibility", 
                String.format("Incompatible units: %s and %s", value1.getUnit(), value2.getUnit()));
        }
        
        if (value1.getType() != value2.getType()) {
            result.addError("type_compatibility", 
                String.format("Incompatible types: %s and %s", value1.getType(), value2.getType()));
        }
    }
    
    /**
     * Validates input strings before conversion to Value objects
     */
    public ValidationResult validateInput(String input) {
        ValidationResult.Builder result = ValidationResult.builder();
        
        if (StringUtils.isBlank(input)) {
            result.addError("input", "Input cannot be empty");
            return result.build();
        }
        
        // Remove whitespace for validation
        String trimmed = input.trim();
        
        // Check for basic numeric format
        if (!Pattern.matches("^[+-]?\\d*\\.?\\d+([eE][+-]?\\d+)?$", trimmed)) {
            result.addError("format", "Invalid numeric format");
        }
        
        // Check for special values
        if (trimmed.toLowerCase().contains("infinity") || 
            trimmed.toLowerCase().contains("nan")) {
            result.addError("special_value", "Infinity and NaN are not supported");
        }
        
        // Check length constraints
        if (trimmed.length() > 50) {
            result.addError("length", "Input too long (max 50 characters)");
        }
        
        return result.build();
    }
    
    /**
     * Internal validation rule class
     */
    private static class ValidationRule {
        private final Predicate<Value> predicate;
        private final String message;
        
        public ValidationRule(Predicate<Value> predicate, String message) {
            this.predicate = predicate;
            this.message = message;
        }
        
        public Predicate<Value> getPredicate() { return predicate; }
        public String getMessage() { return message; }
    }
}