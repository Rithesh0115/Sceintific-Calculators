# Scientific Calculator Project

## Overview
A functional Scientific Calculator application built with Java and JavaFX.

## Prerequisites
-   **Java Development Kit (JDK)**: The project is configured to use **BellSoft Liberica JDK 21 (Full)**, which was installed during setup.

## How to Run
1.  **Run**: Double-click `build.bat`.
    -   The script is pre-configured to point to the installed Liberica JDK location.

## Logic & Design

### Mathematical Logic
The core logic resides in `CalculatorModel.java`. It supports:
-   **Binary Operations**: Addition, Subtraction, Multiplication, Division.
-   **Scientific Functions**:
    -   Trigonometric (sin, cos, tan) - handles degrees vs radians conversion.
    -   Logarithmic (log, ln).
    -   Factorial (iterative implementation).
    -   Power and Square Root.

### Event Handling
-   **Controller Pattern**: The `CalculatorController` class handles logic for button presses.
-   **Event Loop**: `ScientificCalculatorApp` creates buttons and assigns `setOnAction` listeners that delegate to controller methods (`handleNumber`, `handleOperator`, etc.).
-   **Keyboard Support**: `setOnKeyPressed` on the main Scene captures keyboard input for digits, operators, and Enter/Backspace keys.

### Error Handling
-   **ArithmeticException**: Used for Division by Zero and invalid scientific inputs (e.g., negative sqrt).
-   **UI Feedback**: When an error occurs, the display shows "Error" and resets the input state for the next calculation.

## Class Structure
-   `ScientificCalculatorApp`: Main entry point, UI construction.
-   `CalculatorModel`: Pure math logic.
-   `CalculatorController`: Bridges UI events to Model logic.
