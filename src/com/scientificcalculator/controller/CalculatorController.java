package com.scientificcalculator.controller;

import com.scientificcalculator.model.CalculatorModel;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;

public class CalculatorController {
    private CalculatorModel model;
    private TextField display;

    private double firstOperand = 0;
    private String currentOperator = "";
    private boolean startNewInput = true;

    public CalculatorController(CalculatorModel model, TextField display) {
        this.model = model;
        this.display = display;
    }

    public void handleNumber(String number) {
        if (startNewInput) {
            display.setText(number);
            startNewInput = false;
        } else {
            display.setText(display.getText() + number);
        }
    }

    public void handleOperator(String operator) {
        if (!currentOperator.isEmpty() && !startNewInput) {
            // Chain calculation if operator is pressed without equals
            calculate();
        }

        try {
            firstOperand = Double.parseDouble(display.getText());
            currentOperator = operator;
            startNewInput = true;
        } catch (NumberFormatException e) {
            display.setText("Error");
        }
    }

    public void calculate() {
        if (currentOperator.isEmpty())
            return;

        try {
            double secondOperand = Double.parseDouble(display.getText());
            double result = model.calculateBinary(firstOperand, secondOperand, currentOperator);

            // Format result to remove decimal if integer
            if (result == (long) result) {
                display.setText(String.format("%d", (long) result));
            } else {
                display.setText(String.valueOf(result));
            }

            currentOperator = "";
            startNewInput = true;
        } catch (ArithmeticException e) {
            display.setText("Error");
            startNewInput = true;
        }
    }

    public void handleScientific(String function) {
        try {
            double value = Double.parseDouble(display.getText());
            double result = model.calculateUnary(value, function);

            if (result == (long) result) {
                display.setText(String.format("%d", (long) result));
            } else {
                display.setText(String.valueOf(result));
            }

            startNewInput = true;
        } catch (ArithmeticException | NumberFormatException e) {
            display.setText("Error");
            startNewInput = true;
        }
    }

    public void handleClear() {
        display.setText("0");
        firstOperand = 0;
        currentOperator = "";
        startNewInput = true;
    }

    public void handleDelete() {
        String currentText = display.getText();
        if (currentText.length() > 0 && !currentText.equals("Error")) {
            display.setText(currentText.substring(0, currentText.length() - 1));
            if (display.getText().isEmpty()) {
                display.setText("0");
                startNewInput = true;
            }
        }
    }

    public void toggleSign() {
        try {
            double value = Double.parseDouble(display.getText());
            if (value != 0) {
                value = value * -1;
                if (value == (long) value) {
                    display.setText(String.format("%d", (long) value));
                } else {
                    display.setText(String.valueOf(value));
                }
            }
        } catch (Exception e) {
        }
    }
}
