package com.demo.calculator.controller;

import com.demo.calculator.model.CalculationRequest;
import com.demo.calculator.model.CalculationResult;
import com.demo.calculator.service.CalculatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/calculator")
@CrossOrigin(origins = "*")
public class CalculatorController {

    @Autowired
    private CalculatorService calculatorService;

    // Health check endpoint
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of(
            "status", "UP",
            "app", "Demo Calculator",
            "version", "1.0.0"
        ));
    }

    // Main calculate endpoint - POST /api/calculator/calculate
    // Body: { "num1": 10, "num2": 5, "operation": "add" }
    @PostMapping("/calculate")
    public ResponseEntity<CalculationResult> calculate(@RequestBody CalculationRequest request) {
        CalculationResult result = calculatorService.calculate(request);
        if (!result.isSuccess()) {
            return ResponseEntity.badRequest().body(result);
        }
        return ResponseEntity.ok(result);
    }

    // Convenience GET endpoints for each operation
    @GetMapping("/add")
    public ResponseEntity<CalculationResult> add(
            @RequestParam double num1,
            @RequestParam double num2) {
        CalculationRequest req = new CalculationRequest(num1, num2, "add");
        return ResponseEntity.ok(calculatorService.calculate(req));
    }

    @GetMapping("/subtract")
    public ResponseEntity<CalculationResult> subtract(
            @RequestParam double num1,
            @RequestParam double num2) {
        CalculationRequest req = new CalculationRequest(num1, num2, "subtract");
        return ResponseEntity.ok(calculatorService.calculate(req));
    }

    @GetMapping("/multiply")
    public ResponseEntity<CalculationResult> multiply(
            @RequestParam double num1,
            @RequestParam double num2) {
        CalculationRequest req = new CalculationRequest(num1, num2, "multiply");
        return ResponseEntity.ok(calculatorService.calculate(req));
    }

    @GetMapping("/divide")
    public ResponseEntity<CalculationResult> divide(
            @RequestParam double num1,
            @RequestParam double num2) {
        CalculationRequest req = new CalculationRequest(num1, num2, "divide");
        CalculationResult result = calculatorService.calculate(req);
        if (!result.isSuccess()) {
            return ResponseEntity.badRequest().body(result);
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/power")
    public ResponseEntity<CalculationResult> power(
            @RequestParam double num1,
            @RequestParam double num2) {
        CalculationRequest req = new CalculationRequest(num1, num2, "power");
        return ResponseEntity.ok(calculatorService.calculate(req));
    }
}
