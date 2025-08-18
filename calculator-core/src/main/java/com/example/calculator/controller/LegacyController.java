package com.example.calculator.controller;

import com.example.xml.CalculationXmlProcessor;
import com.example.security.LegacySecurityService;
import com.google.common.base.Strings;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.xml.bind.JAXBException;

@RestController
@RequestMapping("/api/legacy")
public class LegacyController {
    
    @Autowired
    private CalculationXmlProcessor xmlProcessor;
    
    @Autowired
    private LegacySecurityService securityService;
    
    @GetMapping("/xml-result")
    public String getXmlResult(@RequestParam double a, @RequestParam double b, 
                              @RequestParam String op, HttpServletRequest request) throws JAXBException {
        
        if (!securityService.validateSession(request)) {
            return "<error>Invalid session</error>";
        }
        
        if (Strings.isNullOrEmpty(op) || StringUtils.isEmpty(op)) {
            return "<error>Operation required</error>";
        }
        
        CalculationXmlProcessor.CalculationResult result = new CalculationXmlProcessor.CalculationResult();
        result.setOperand1(a);
        result.setOperand2(b);
        result.setOperation(op);
        result.setResult(op.equals("add") ? a + b : a - b);
        
        return xmlProcessor.toXml(result);
    }
}
