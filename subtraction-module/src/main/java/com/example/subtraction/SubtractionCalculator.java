package com.example.subtraction;

import java.math.BigDecimal;

/**
 * Command-line calculator for subtraction operations
 * @deprecated Standalone calculator using deprecated patterns
 */
@Deprecated
public class SubtractionCalculator {
    
    public static void main(String[] args) {
        if (args.length < 2) {
            System.err.println("Usage: java SubtractionCalculator <number1> <number2> [number3] ...");
            System.err.println("Example: java SubtractionCalculator 15.8 5.3");
            System.exit(1);
        }
        
        try {
            SubtractionService service = new SubtractionService();
            
            if (args.length == 2) {
                // Simple subtraction of two numbers
                BigDecimal a = new BigDecimal(args[0]);
                BigDecimal b = new BigDecimal(args[1]);
                BigDecimal result = service.subtract(a, b);
                
                System.out.println("🧮 DEPRECATED SUBTRACTION MODULE");
                System.out.println("=================================");
                System.out.println("Operation: " + a + " - " + b);
                System.out.println("Result: " + result);
                System.out.println("Module: subtraction-module");
                System.out.println("=================================");
            } else {
                // Multiple number subtraction
                BigDecimal base = new BigDecimal(args[0]);
                BigDecimal[] numbersToSubtract = new BigDecimal[args.length - 1];
                for (int i = 1; i < args.length; i++) {
                    numbersToSubtract[i - 1] = new BigDecimal(args[i]);
                }
                
                BigDecimal result = service.subtractMultiple(base, numbersToSubtract);
                
                System.out.println("🧮 DEPRECATED SUBTRACTION MODULE (Multiple)");
                System.out.println("============================================");
                System.out.print("Operation: " + base);
                for (BigDecimal num : numbersToSubtract) {
                    System.out.print(" - " + num);
                }
                System.out.println();
                System.out.println("Result: " + result);
                System.out.println("Module: subtraction-module");
                System.out.println("============================================");
            }
            
        } catch (NumberFormatException e) {
            System.err.println("Error: Invalid number format. Please provide valid decimal numbers.");
            System.exit(1);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            System.exit(1);
        }
    }
}