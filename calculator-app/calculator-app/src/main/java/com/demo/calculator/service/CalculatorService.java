package com.demo.calculator.service;

import com.demo.calculator.model.CalculationRequest;
import com.demo.calculator.model.CalculationResult;
import org.springframework.stereotype.Service;

@Service
public class CalculatorService {

    public CalculationResult calculate(CalculationRequest request) {
        double num1 = request.getNum1();
        double num2 = request.getNum2();
        String operation = request.getOperation();

        if (operation == null || operation.isBlank()) {
            return new CalculationResult("Operation cannot be empty.");
        }

        return switch (operation.toLowerCase()) {
            case "add"      -> new CalculationResult(num1, num2, operation, add(num1, num2));
            case "subtract" -> new CalculationResult(num1, num2, operation, subtract(num1, num2));
            case "multiply" -> new CalculationResult(num1, num2, operation, multiply(num1, num2));
            case "divide"   -> divide(num1, num2, operation);
            case "modulus"  -> modulus(num1, num2, operation);
            case "power"    -> new CalculationResult(num1, num2, operation, power(num1, num2));
            default         -> new CalculationResult("Unknown operation: " + operation);
        };
    }

    public double add(double a, double b)      { return a + b; }
    public double subtract(double a, double b) { return a - b; }
    public double multiply(double a, double b) { return a * b; }
    public double power(double a, double b)    { return Math.pow(a, b); }

    public CalculationResult divide(double a, double b, String op) {
        if (b == 0) return new CalculationResult("Division by zero is not allowed.");
        return new CalculationResult(a, b, op, a / b);
    }

    public CalculationResult modulus(double a, double b, String op) {
        if (b == 0) return new CalculationResult("Modulus by zero is not allowed.");
        return new CalculationResult(a, b, op, a % b);
    }
}
