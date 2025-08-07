package com.example.validation;

import org.apache.commons.lang3.builder.ToStringBuilder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Immutable result of validation operations.
 * Contains errors, warnings, and overall validation status.
 */
public final class ValidationResult {
    
    private final List<ValidationError> errors;
    private final List<ValidationWarning> warnings;
    private final boolean valid;
    
    private ValidationResult(List<ValidationError> errors, List<ValidationWarning> warnings) {
        this.errors = Collections.unmodifiableList(new ArrayList<>(errors));
        this.warnings = Collections.unmodifiableList(new ArrayList<>(warnings));
        this.valid = errors.isEmpty();
    }
    
    public static Builder builder() {
        return new Builder();
    }
    
    public static ValidationResult valid() {
        return new ValidationResult(Collections.emptyList(), Collections.emptyList());
    }
    
    public static ValidationResult invalid(String field, String message) {
        return builder().addError(field, message).build();
    }
    
    // Getters
    public boolean isValid() { return valid; }
    public boolean hasErrors() { return !errors.isEmpty(); }
    public boolean hasWarnings() { return !warnings.isEmpty(); }
    
    public List<ValidationError> getErrors() { return errors; }
    public List<ValidationWarning> getWarnings() { return warnings; }
    
    public int getErrorCount() { return errors.size(); }
    public int getWarningCount() { return warnings.size(); }
    
    // Convenience methods
    public String getFirstErrorMessage() {
        return errors.isEmpty() ? null : errors.get(0).getMessage();
    }
    
    public List<String> getAllErrorMessages() {
        return errors.stream()
                .map(ValidationError::getMessage)
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }
    
    public List<String> getAllWarningMessages() {
        return warnings.stream()
                .map(ValidationWarning::getMessage)
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }
    
    // Combination methods
    public ValidationResult combine(ValidationResult other) {
        if (other == null) return this;
        
        List<ValidationError> combinedErrors = new ArrayList<>(this.errors);
        combinedErrors.addAll(other.errors);
        
        List<ValidationWarning> combinedWarnings = new ArrayList<>(this.warnings);
        combinedWarnings.addAll(other.warnings);
        
        return new ValidationResult(combinedErrors, combinedWarnings);
    }
    
    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("valid", valid)
                .append("errorCount", errors.size())
                .append("warningCount", warnings.size())
                .append("errors", errors)
                .append("warnings", warnings)
                .toString();
    }
    
    /**
     * Builder for creating ValidationResult instances
     */
    public static class Builder {
        private final List<ValidationError> errors = new ArrayList<>();
        private final List<ValidationWarning> warnings = new ArrayList<>();
        
        public Builder addError(String field, String message) {
            errors.add(new ValidationError(field, message));
            return this;
        }
        
        public Builder addWarning(String field, String message) {
            warnings.add(new ValidationWarning(field, message));
            return this;
        }
        
        public Builder addErrors(List<ValidationError> errors) {
            this.errors.addAll(errors);
            return this;
        }
        
        public Builder addWarnings(List<ValidationWarning> warnings) {
            this.warnings.addAll(warnings);
            return this;
        }
        
        public ValidationResult build() {
            return new ValidationResult(errors, warnings);
        }
    }
}