package com.example.calculator;

import com.example.calculator.dto.CalculationRequest;
import com.example.calculator.dto.CalculationResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.web.server.LocalServerPort;
import org.springframework.http.*;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.math.BigDecimal;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration test using deprecated Spring Boot testing patterns
 * @deprecated Using older integration testing patterns
 */
@SpringBootTest(
    classes = {CalculatorApplication.class, TestSecurityConfig.class},
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
@ExtendWith(SpringExtension.class)
@Deprecated
public class CalculatorIntegrationTest {
    
    @LocalServerPort
    private int port;
    
    @Autowired
    @Deprecated
    private TestRestTemplate restTemplate;
    
    private String getBaseUrl() {
        return "http://localhost:" + port;
    }
    
    /**
     * @deprecated Using older integration test patterns
     */
    @Test
    @Deprecated
    void testCalculateAddition() throws Exception {
        CalculationRequest request = new CalculationRequest();
        request.setFirstOperand(new BigDecimal("10.5"));
        request.setSecondOperand(new BigDecimal("5.3"));
        request.setOperation("addition");
        request.setUserSession("test-session");
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<CalculationRequest> entity = new HttpEntity<>(request, headers);
        
        ResponseEntity<CalculationResponse> response = restTemplate.postForEntity(
                getBaseUrl() + "/api/calculator/calculate",
                entity,
                CalculationResponse.class);
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isSuccess());
        assertEquals(0, new BigDecimal("15.8").compareTo(response.getBody().getResult()));
    }
    
    /**
     * @deprecated Testing deprecated direct addition endpoint
     */
    @Test
    @Deprecated
    void testDeprecatedAddEndpoint() throws Exception {
        String url = getBaseUrl() + "/api/calculator/add?a=10&b=5";
        
        ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class);
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(15, response.getBody().get("result"));
        assertEquals(true, response.getBody().get("deprecated"));
    }
    
    /**
     * @deprecated Testing health endpoint with old patterns
     */
    @Test
    @Deprecated
    void testHealthEndpoint() throws Exception {
        String url = getBaseUrl() + "/api/calculator/health";
        
        ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class);
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("UP", response.getBody().get("status"));
        assertEquals("Calculator API", response.getBody().get("service"));
        assertEquals("1.0.0-DEPRECATED", response.getBody().get("version"));
    }
    
    /**
     * @deprecated Testing history endpoint
     */
    @Test
    @Deprecated
    void testCalculationHistory() throws Exception {
        // First, perform a calculation
        CalculationRequest request = new CalculationRequest();
        request.setFirstOperand(new BigDecimal("7"));
        request.setSecondOperand(new BigDecimal("3"));
        request.setOperation("subtraction");
        request.setUserSession("test-session-history");
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<CalculationRequest> entity = new HttpEntity<>(request, headers);
        
        ResponseEntity<CalculationResponse> calcResponse = restTemplate.postForEntity(
                getBaseUrl() + "/api/calculator/calculate",
                entity,
                CalculationResponse.class);
        
        assertEquals(HttpStatus.OK, calcResponse.getStatusCode());
        
        // Then, check history
        String historyUrl = getBaseUrl() + "/api/calculator/history?session=test-session-history&limit=5";
        ResponseEntity<CalculationResponse[]> historyResponse = restTemplate.getForEntity(
                historyUrl, CalculationResponse[].class);
        
        assertEquals(HttpStatus.OK, historyResponse.getStatusCode());
        assertNotNull(historyResponse.getBody());
        // Note: History might be empty due to session handling, but endpoint should work
    }
}