package com.example.value;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.common.collect.ImmutableMap;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Immutable metadata container for Value objects.
 * Provides extensible key-value storage for additional value properties.
 */
public final class ValueMetadata implements Serializable {
    
    private static final long serialVersionUID = 1L;
    private static final ValueMetadata EMPTY = new ValueMetadata(ImmutableMap.of());
    
    private final ImmutableMap<String, Object> properties;
    
    @JsonCreator
    public ValueMetadata(@JsonProperty("properties") Map<String, Object> properties) {
        this.properties = properties != null ? 
            ImmutableMap.copyOf(properties) : ImmutableMap.of();
    }
    
    public static ValueMetadata empty() {
        return EMPTY;
    }
    
    public static ValueMetadata of(String key, Object value) {
        return new ValueMetadata(ImmutableMap.of(key, value));
    }
    
    public static ValueMetadata of(String key1, Object value1, String key2, Object value2) {
        return new ValueMetadata(ImmutableMap.of(key1, value1, key2, value2));
    }
    
    public static Builder builder() {
        return new Builder();
    }
    
    // Getters
    public Map<String, Object> getProperties() {
        return properties;
    }
    
    public Optional<Object> get(String key) {
        return Optional.ofNullable(properties.get(key));
    }
    
    public <T> Optional<T> get(String key, Class<T> type) {
        return get(key).filter(type::isInstance).map(type::cast);
    }
    
    public Object getOrDefault(String key, Object defaultValue) {
        return properties.getOrDefault(key, defaultValue);
    }
    
    public boolean containsKey(String key) {
        return properties.containsKey(key);
    }
    
    public boolean isEmpty() {
        return properties.isEmpty();
    }
    
    public int size() {
        return properties.size();
    }
    
    // Operations
    public ValueMetadata with(String key, Object value) {
        Map<String, Object> newProperties = new HashMap<>(properties);
        newProperties.put(key, value);
        return new ValueMetadata(newProperties);
    }
    
    public ValueMetadata without(String key) {
        if (!properties.containsKey(key)) {
            return this;
        }
        Map<String, Object> newProperties = new HashMap<>(properties);
        newProperties.remove(key);
        return new ValueMetadata(newProperties);
    }
    
    public ValueMetadata merge(ValueMetadata other) {
        if (other == null || other.isEmpty()) {
            return this;
        }
        if (this.isEmpty()) {
            return other;
        }
        
        Map<String, Object> merged = new HashMap<>(this.properties);
        merged.putAll(other.properties);
        return new ValueMetadata(merged);
    }
    
    // Common metadata keys as constants
    public static final String SOURCE = "source";
    public static final String PRECISION = "precision";
    public static final String SCALE = "scale";
    public static final String ORIGIN_MODULE = "originModule";
    public static final String CALCULATION_ID = "calculationId";
    public static final String USER_ID = "userId";
    public static final String TAGS = "tags";
    public static final String VALIDATION_RULES = "validationRules";
    public static final String CONVERSION_HISTORY = "conversionHistory";
    
    // Convenience methods for common metadata
    public Optional<String> getSource() {
        return get(SOURCE, String.class);
    }
    
    public Optional<Integer> getPrecision() {
        return get(PRECISION, Integer.class);
    }
    
    public Optional<String> getOriginModule() {
        return get(ORIGIN_MODULE, String.class);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        ValueMetadata that = (ValueMetadata) obj;
        return new EqualsBuilder()
                .append(properties, that.properties)
                .isEquals();
    }
    
    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37)
                .append(properties)
                .toHashCode();
    }
    
    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("properties", properties)
                .toString();
    }
    
    /**
     * Builder for creating ValueMetadata instances
     */
    public static class Builder {
        private final Map<String, Object> properties = new HashMap<>();
        
        public Builder put(String key, Object value) {
            properties.put(key, value);
            return this;
        }
        
        public Builder source(String source) {
            return put(SOURCE, source);
        }
        
        public Builder precision(Integer precision) {
            return put(PRECISION, precision);
        }
        
        public Builder originModule(String module) {
            return put(ORIGIN_MODULE, module);
        }
        
        public Builder calculationId(String calculationId) {
            return put(CALCULATION_ID, calculationId);
        }
        
        public Builder userId(String userId) {
            return put(USER_ID, userId);
        }
        
        public ValueMetadata build() {
            return new ValueMetadata(properties);
        }
    }
}