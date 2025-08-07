package com.example.addition;

import java.math.BigDecimal;

/**
 * Command-line calculator for addition operations
 * @deprecated Standalone calculator using deprecated patterns
 */
@Deprecated
public class AdditionCalculator {
    
    public static void main(String[] args) {
        if (args.length < 2) {
            System.err.println("Usage: java AdditionCalculator <number1> <number2> [number3] ...");
            System.err.println("Example: java AdditionCalculator 10.5 5.3");
            System.exit(1);
        }
        
        try {
            AdditionService service = new AdditionService();
            
            if (args.length == 2) {
                // Simple addition of two numbers
                BigDecimal a = new BigDecimal(args[0]);
                BigDecimal b = new BigDecimal(args[1]);
                BigDecimal result = service.add(a, b);
                
                System.out.println("🧮 DEPRECATED ADDITION MODULE");
                System.out.println("==============================");
                System.out.println("Operation: " + a + " + " + b);
                System.out.println("Result: " + result);
                System.out.println("Module: addition-module");
                System.out.println("==============================");
            } else {
                // Multiple number addition
                BigDecimal[] numbers = new BigDecimal[args.length];
                for (int i = 0; i < args.length; i++) {
                    numbers[i] = new BigDecimal(args[i]);
                }
                
                BigDecimal result = service.addMultiple(numbers);
                
                System.out.println("🧮 DEPRECATED ADDITION MODULE (Multiple)");
                System.out.println("=========================================");
                System.out.print("Operation: ");
                for (int i = 0; i < numbers.length; i++) {
                    System.out.print(numbers[i]);
                    if (i < numbers.length - 1) System.out.print(" + ");
                }
                System.out.println();
                System.out.println("Result: " + result);
                System.out.println("Module: addition-module");
                System.out.println("=========================================");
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