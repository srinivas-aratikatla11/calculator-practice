package com.demo.calculator;

import com.demo.calculator.model.CalculationRequest;
import com.demo.calculator.model.CalculationResult;
import com.demo.calculator.service.CalculatorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorServiceTest {

    private CalculatorService service;

    @BeforeEach
    void setUp() {
        service = new CalculatorService();
    }

    @Test
    void testAdd() {
        CalculationResult result = service.calculate(new CalculationRequest(10, 5, "add"));
        assertTrue(result.isSuccess());
        assertEquals(15.0, result.getResult());
    }

    @Test
    void testSubtract() {
        CalculationResult result = service.calculate(new CalculationRequest(10, 5, "subtract"));
        assertTrue(result.isSuccess());
        assertEquals(5.0, result.getResult());
    }

    @Test
    void testMultiply() {
        CalculationResult result = service.calculate(new CalculationRequest(4, 6, "multiply"));
        assertTrue(result.isSuccess());
        assertEquals(24.0, result.getResult());
    }

    @Test
    void testDivide() {
        CalculationResult result = service.calculate(new CalculationRequest(10, 2, "divide"));
        assertTrue(result.isSuccess());
        assertEquals(5.0, result.getResult());
    }

    @Test
    void testDivideByZero() {
        CalculationResult result = service.calculate(new CalculationRequest(10, 0, "divide"));
        assertFalse(result.isSuccess());
        assertNotNull(result.getErrorMessage());
    }

    @Test
    void testPower() {
        CalculationResult result = service.calculate(new CalculationRequest(2, 10, "power"));
        assertTrue(result.isSuccess());
        assertEquals(1024.0, result.getResult());
    }

    @Test
    void testUnknownOperation() {
        CalculationResult result = service.calculate(new CalculationRequest(1, 1, "blah"));
        assertFalse(result.isSuccess());
    }
}
