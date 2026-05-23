package com.demo.calculator.model;

public class CalculationResult {
    private double num1;
    private double num2;
    private String operation;
    private double result;
    private String expression;
    private boolean success;
    private String errorMessage;

    public CalculationResult() {}

    // Success result
    public CalculationResult(double num1, double num2, String operation, double result) {
        this.num1 = num1;
        this.num2 = num2;
        this.operation = operation;
        this.result = result;
        this.success = true;
        this.expression = buildExpression(num1, num2, operation, result);
    }

    // Error result
    public CalculationResult(String errorMessage) {
        this.success = false;
        this.errorMessage = errorMessage;
    }

    private String buildExpression(double n1, double n2, String op, double res) {
        String symbol = switch (op.toLowerCase()) {
            case "add" -> "+";
            case "subtract" -> "-";
            case "multiply" -> "×";
            case "divide" -> "÷";
            default -> op;
        };
        return n1 + " " + symbol + " " + n2 + " = " + res;
    }

    public double getNum1() { return num1; }
    public void setNum1(double num1) { this.num1 = num1; }

    public double getNum2() { return num2; }
    public void setNum2(double num2) { this.num2 = num2; }

    public String getOperation() { return operation; }
    public void setOperation(String operation) { this.operation = operation; }

    public double getResult() { return result; }
    public void setResult(double result) { this.result = result; }

    public String getExpression() { return expression; }
    public void setExpression(String expression) { this.expression = expression; }

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }
}
