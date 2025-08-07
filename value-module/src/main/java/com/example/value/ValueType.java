package com.example.value;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Enumeration representing different types of values that can be handled
 * by the calculator system.
 */
public enum ValueType {
    NUMERIC("numeric"),
    CURRENCY("currency"),
    PERCENTAGE("percentage"),
    SCIENTIFIC("scientific"),
    ENGINEERING("engineering"),
    COMPLEX("complex"),
    VECTOR("vector"),
    MATRIX("matrix");
    
    private final String value;
    
    ValueType(String value) {
        this.value = value;
    }
    
    @JsonValue
    public String getValue() {
        return value;
    }
    
    @JsonCreator
    public static ValueType fromValue(String value) {
        for (ValueType type : ValueType.values()) {
            if (type.value.equalsIgnoreCase(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown ValueType: " + value);
    }
    
    public boolean isNumeric() {
        return this == NUMERIC || this == CURRENCY || this == PERCENTAGE;
    }
    
    public boolean isAdvanced() {
        return this == SCIENTIFIC || this == ENGINEERING || this == COMPLEX;
    }
    
    public boolean isMultiDimensional() {
        return this == VECTOR || this == MATRIX;
    }
}