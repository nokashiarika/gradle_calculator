package com.example.calculator.controller;

import com.example.calculator.dto.CalculationRequest;
import com.example.calculator.dto.CalculationResponse;
import com.example.calculator.service.CalculatorService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * REST Controller for calculator operations using deprecated patterns
 * @deprecated Using older Spring MVC patterns and field injection
 */
@RestController
@RequestMapping("/api/calculator")
@Slf4j
@Deprecated
public class CalculatorController {
    
    // Using deprecated field injection
    @Autowired
    @Deprecated
    private CalculatorService calculatorService;
    
    /**
     * Perform calculation
     * @deprecated Using older controller patterns
     */
    @PostMapping("/calculate")
    @Deprecated
    public ResponseEntity<CalculationResponse> calculate(@RequestBody CalculationRequest request,
                                                        HttpServletRequest httpRequest) {
        log.info("Received calculation request from IP: {}", httpRequest.getRemoteAddr());
        
        // Set user session if not provided (deprecated approach)
        if (request.getUserSession() == null || request.getUserSession().trim().isEmpty()) {
            request.setUserSession(httpRequest.getSession().getId());
        }
        
        CalculationResponse response = calculatorService.calculate(request);
        
        if (response.isSuccess()) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    /**
     * Get calculation history
     * @deprecated Using older controller patterns
     */
    @GetMapping("/history")
    @Deprecated
    public ResponseEntity<List<CalculationResponse>> getHistory(
            @RequestParam(value = "session", required = false) String userSession,
            @RequestParam(value = "limit", defaultValue = "10") int limit,
            HttpServletRequest httpRequest) {
        
        // Use current session if not provided (deprecated approach)
        if (userSession == null || userSession.trim().isEmpty()) {
            userSession = httpRequest.getSession().getId();
        }
        
        List<CalculationResponse> history = calculatorService.getCalculationHistory(userSession, limit);
        return ResponseEntity.ok(history);
    }
    
    /**
     * Health check endpoint
     * @deprecated Using older health check patterns
     */
    @GetMapping("/health")
    @Deprecated
    public ResponseEntity<Map<String, String>> health() {
        Map<String, String> status = new HashMap<>();
        status.put("status", "UP");
        status.put("service", "Calculator API");
        status.put("version", "1.0.0-DEPRECATED");
        status.put("java.version", System.getProperty("java.version"));
        
        return ResponseEntity.ok(status);
    }
    
    /**
     * Simple addition endpoint (deprecated direct operation)
     * @deprecated Use /calculate endpoint instead
     */
    @GetMapping("/add")
    @Deprecated
    public ResponseEntity<Map<String, Object>> addNumbers(
            @RequestParam("a") String firstNumber,
            @RequestParam("b") String secondNumber,
            HttpServletRequest httpRequest) {
        
        log.warn("Using deprecated direct addition endpoint");
        
        try {
            CalculationRequest request = new CalculationRequest();
            request.setFirstOperand(new java.math.BigDecimal(firstNumber));
            request.setSecondOperand(new java.math.BigDecimal(secondNumber));
            request.setOperation("addition");
            request.setUserSession(httpRequest.getSession().getId());
            
            CalculationResponse response = calculatorService.calculate(request);
            
            // Old-style response format
            Map<String, Object> result = new HashMap<>();
            result.put("result", response.getResult());
            result.put("operation", "addition");
            result.put("deprecated", true);
            
            return ResponseEntity.ok(result);
            
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", e.getMessage());
            error.put("deprecated", true);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }
    }
}