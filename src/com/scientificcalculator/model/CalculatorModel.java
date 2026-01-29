package com.scientificcalculator.model;

/**
 * Handles all mathematical logic for the Scientific Calculator.
 */
public class CalculatorModel {

    private double currentResult;
    private boolean isDegreeMode; // true for Degrees, false for Radians

    public CalculatorModel() {
        this.currentResult = 0;
        this.isDegreeMode = true; // Default to Degrees
    }

    public void setDegreeMode(boolean isDegreeMode) {
        this.isDegreeMode = isDegreeMode;
    }

    public boolean isDegreeMode() {
        return isDegreeMode;
    }

    /**
     * Performs basic arithmetic operations.
     */
    public double calculateBinary(double num1, double num2, String operator) throws ArithmeticException {
        switch (operator) {
            case "+":
                return num1 + num2;
            case "-":
                return num1 - num2;
            case "*":
                return num1 * num2;
            case "/":
                if (num2 == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return num1 / num2;
            case "^": // Power
                return Math.pow(num1, num2);
            default:
                throw new IllegalArgumentException("Unknown operator: " + operator);
        }
    }

    /**
     * Performs unary operations (scientific functions).
     */
    public double calculateUnary(double num, String operator) throws ArithmeticException {
        switch (operator) {
            case "sin":
                return isDegreeMode ? Math.sin(Math.toRadians(num)) : Math.sin(num);
            case "cos":
                return isDegreeMode ? Math.cos(Math.toRadians(num)) : Math.cos(num);
            case "tan":
                return isDegreeMode ? Math.tan(Math.toRadians(num)) : Math.tan(num);
            case "log":
                if (num <= 0) throw new ArithmeticException("Invalid input for log");
                return Math.log10(num);
            case "ln":
                 if (num <= 0) throw new ArithmeticException("Invalid input for ln");
                return Math.log(num);
            case "sqrt":
                if (num < 0) throw new ArithmeticException("Invalid input for sqrt");
                return Math.sqrt(num);
            case "!":
                if (num < 0 || num != Math.floor(num)) throw new ArithmeticException("Factorial requires non-negative integer");
                return factorial((int) num);
            default:
                throw new IllegalArgumentException("Unknown operator: " + operator);
        }
    }

    private double factorial(int n) {
        if (n == 0) return 1;
        double fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }
}
