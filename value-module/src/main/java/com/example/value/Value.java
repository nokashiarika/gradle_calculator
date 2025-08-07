package com.example.value;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.common.collect.ImmutableMap;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.Map;
import java.util.UUID;

/**
 * Immutable Value class representing a numerical value with metadata.
 * This is the core domain object used across all calculation modules.
 */
public final class Value implements Serializable, Comparable<Value> {
    
    private static final long serialVersionUID = 1L;
    private static final MathContext MATH_CONTEXT = new MathContext(34, RoundingMode.HALF_UP);
    
    @NotNull
    private final UUID id;
    
    @NotNull
    private final BigDecimal amount;
    
    @NotNull
    private final String unit;
    
    @NotNull
    private final ValueType type;
    
    @NotNull
    private final Instant createdAt;
    
    @NotNull
    private final ValueMetadata metadata;
    
    @JsonCreator
    public Value(@JsonProperty("id") UUID id,
                @JsonProperty("amount") BigDecimal amount,
                @JsonProperty("unit") String unit,
                @JsonProperty("type") ValueType type,
                @JsonProperty("createdAt") Instant createdAt,
                @JsonProperty("metadata") ValueMetadata metadata) {
        this.id = id != null ? id : UUID.randomUUID();
        this.amount = amount != null ? amount : BigDecimal.ZERO;
        this.unit = unit != null ? unit : "NUMBER";
        this.type = type != null ? type : ValueType.NUMERIC;
        this.createdAt = createdAt != null ? createdAt : Instant.now();
        this.metadata = metadata != null ? metadata : ValueMetadata.empty();
    }
    
    // Factory methods
    public static Value of(BigDecimal amount) {
        return new Value(null, amount, "NUMBER", ValueType.NUMERIC, null, null);
    }
    
    public static Value of(double amount) {
        return of(BigDecimal.valueOf(amount));
    }
    
    public static Value of(int amount) {
        return of(BigDecimal.valueOf(amount));
    }
    
    public static Value of(long amount) {
        return of(BigDecimal.valueOf(amount));
    }
    
    public static Value withUnit(BigDecimal amount, String unit) {
        return new Value(null, amount, unit, ValueType.NUMERIC, null, null);
    }
    
    public static Value withMetadata(BigDecimal amount, ValueMetadata metadata) {
        return new Value(null, amount, "NUMBER", ValueType.NUMERIC, null, metadata);
    }
    
    // Arithmetic operations that return new Value instances
    public Value add(Value other) {
        validateCompatibility(other);
        BigDecimal result = this.amount.add(other.amount, MATH_CONTEXT);
        return new Value(null, result, this.unit, this.type, null, 
                        this.metadata.merge(other.metadata));
    }
    
    public Value subtract(Value other) {
        validateCompatibility(other);
        BigDecimal result = this.amount.subtract(other.amount, MATH_CONTEXT);
        return new Value(null, result, this.unit, this.type, null,
                        this.metadata.merge(other.metadata));
    }
    
    public Value multiply(Value other) {
        validateCompatibility(other);
        BigDecimal result = this.amount.multiply(other.amount, MATH_CONTEXT);
        return new Value(null, result, this.unit, this.type, null,
                        this.metadata.merge(other.metadata));
    }
    
    public Value divide(Value other) {
        validateCompatibility(other);
        if (other.amount.compareTo(BigDecimal.ZERO) == 0) {
            throw new ArithmeticException("Division by zero");
        }
        BigDecimal result = this.amount.divide(other.amount, MATH_CONTEXT);
        return new Value(null, result, this.unit, this.type, null,
                        this.metadata.merge(other.metadata));
    }
    
    public Value power(Value exponent) {
        validateCompatibility(exponent);
        // Using Apache Commons Math for power operation
        double base = this.amount.doubleValue();
        double exp = exponent.amount.doubleValue();
        double result = Math.pow(base, exp);
        return new Value(null, BigDecimal.valueOf(result), this.unit, this.type, null,
                        this.metadata.merge(exponent.metadata));
    }
    
    public Value abs() {
        return new Value(null, this.amount.abs(), this.unit, this.type, null, this.metadata);
    }
    
    public Value negate() {
        return new Value(null, this.amount.negate(), this.unit, this.type, null, this.metadata);
    }
    
    // Conversion methods
    public Value convertTo(String newUnit) {
        // Simple unit conversion - can be extended for complex conversions
        return new Value(this.id, this.amount, newUnit, this.type, this.createdAt, this.metadata);
    }
    
    public Value withType(ValueType newType) {
        return new Value(this.id, this.amount, this.unit, newType, this.createdAt, this.metadata);
    }
    
    public Value withMetadata(ValueMetadata newMetadata) {
        return new Value(this.id, this.amount, this.unit, this.type, this.createdAt, newMetadata);
    }
    
    // Validation
    private void validateCompatibility(Value other) {
        if (!this.unit.equals(other.unit)) {
            throw new IllegalArgumentException(
                String.format("Incompatible units: %s and %s", this.unit, other.unit));
        }
        if (this.type != other.type) {
            throw new IllegalArgumentException(
                String.format("Incompatible types: %s and %s", this.type, other.type));
        }
    }
    
    // Getters
    public UUID getId() { return id; }
    public BigDecimal getAmount() { return amount; }
    public String getUnit() { return unit; }
    public ValueType getType() { return type; }
    public Instant getCreatedAt() { return createdAt; }
    public ValueMetadata getMetadata() { return metadata; }
    
    // Convenience methods
    public double asDouble() { return amount.doubleValue(); }
    public int asInt() { return amount.intValue(); }
    public long asLong() { return amount.longValue(); }
    public String asString() { return amount.toString(); }
    
    public boolean isZero() { return amount.compareTo(BigDecimal.ZERO) == 0; }
    public boolean isPositive() { return amount.compareTo(BigDecimal.ZERO) > 0; }
    public boolean isNegative() { return amount.compareTo(BigDecimal.ZERO) < 0; }
    
    @Override
    public int compareTo(Value other) {
        validateCompatibility(other);
        return this.amount.compareTo(other.amount);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Value value = (Value) obj;
        return new EqualsBuilder()
                .append(amount, value.amount)
                .append(unit, value.unit)
                .append(type, value.type)
                .isEquals();
    }
    
    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37)
                .append(amount)
                .append(unit)
                .append(type)
                .toHashCode();
    }
    
    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("id", id)
                .append("amount", amount)
                .append("unit", unit)
                .append("type", type)
                .append("createdAt", createdAt)
                .append("metadata", metadata)
                .toString();
    }
}