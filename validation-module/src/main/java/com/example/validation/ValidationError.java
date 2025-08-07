package com.example.validation;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;

/**
 * Represents a validation error with field and message information.
 */
public final class ValidationError {
    
    private final String field;
    private final String message;
    
    public ValidationError(String field, String message) {
        this.field = field != null ? field : "unknown";
        this.message = message != null ? message : "Validation failed";
    }
    
    public String getField() { return field; }
    public String getMessage() { return message; }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        ValidationError that = (ValidationError) obj;
        return new EqualsBuilder()
                .append(field, that.field)
                .append(message, that.message)
                .isEquals();
    }
    
    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37)
                .append(field)
                .append(message)
                .toHashCode();
    }
    
    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("field", field)
                .append("message", message)
                .toString();
    }
}