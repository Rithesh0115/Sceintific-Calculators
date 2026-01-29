package com.scientificcalculator;

import com.scientificcalculator.controller.CalculatorController;
import com.scientificcalculator.model.CalculatorModel;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ScientificCalculatorApp extends Application {

    private CalculatorController controller;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Scientific Calculator");

        // UI Components
        TextField display = new TextField("0");
        display.setEditable(false);
        display.setMaxHeight(Double.MAX_VALUE);
        display.setAlignment(Pos.CENTER_RIGHT);

        // Model and Controller
        CalculatorModel model = new CalculatorModel();
        controller = new CalculatorController(model, display);

        // Layout
        VBox root = new VBox(10);
        root.setPadding(new Insets(10));
        root.setStyle("-fx-background-color: #202020;");

        GridPane grid = new GridPane();
        grid.setHgap(5);
        grid.setVgap(5);
        grid.setAlignment(Pos.CENTER);

        // Buttons
        // Row 0: Scientific
        addButton(grid, "sin", 0, 1, "scientific-button");
        addButton(grid, "cos", 1, 1, "scientific-button");
        addButton(grid, "tan", 2, 1, "scientific-button");
        addButton(grid, "log", 3, 1, "scientific-button");
        addButton(grid, "ln", 4, 1, "scientific-button");

        // Row 1: Scientific + Clear
        addButton(grid, "!", 0, 2, "scientific-button");
        addButton(grid, "sqrt", 1, 2, "scientific-button");
        addButton(grid, "^", 2, 2, "scientific-button");
        addButton(grid, "C", 3, 2, "operator-button");
        addButton(grid, "DEL", 4, 2, "operator-button");

        // Row 2: Numbers + Ops
        addButton(grid, "7", 0, 3, "number-button");
        addButton(grid, "8", 1, 3, "number-button");
        addButton(grid, "9", 2, 3, "number-button");
        addButton(grid, "/", 3, 3, "operator-button");
        addButton(grid, "(", 4, 3, "scientific-button"); // Placeholder or implement logic if needed

        // Row 3: Numbers + Ops
        addButton(grid, "4", 0, 4, "number-button");
        addButton(grid, "5", 1, 4, "number-button");
        addButton(grid, "6", 2, 4, "number-button");
        addButton(grid, "*", 3, 4, "operator-button");
        addButton(grid, ")", 4, 4, "scientific-button");

        // Row 4: Numbers + Ops
        addButton(grid, "1", 0, 5, "number-button");
        addButton(grid, "2", 1, 5, "number-button");
        addButton(grid, "3", 2, 5, "number-button");
        addButton(grid, "-", 3, 5, "operator-button");
        addButton(grid, "pi", 4, 5, "scientific-button");

        // Row 5: 0, Dot, Equals, Plus
        addButton(grid, "0", 0, 6, 2, 1, "number-button"); // Span 2 cols
        addButton(grid, ".", 2, 6, "number-button");
        addButton(grid, "+", 3, 6, "operator-button");
        addButton(grid, "=", 4, 6, "equals-button");

        // Add Display and Grid to Root
        root.getChildren().addAll(display, grid);
        VBox.setVgrow(display, Priority.ALWAYS);
        VBox.setVgrow(grid, Priority.ALWAYS);

        Scene scene = new Scene(root, 360, 500);

        // Load CSS
        try {
            scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
        } catch (Exception e) {
            System.out.println("Could not load styles.css");
        }

        // Keyboard Support
        scene.setOnKeyPressed(event -> {
            String code = event.getText();
            if (code.matches("[0-9.]"))
                controller.handleNumber(code);
            else if (code.matches("[+\\-*/^]"))
                controller.handleOperator(code);
            else if (event.getCode().toString().equals("ENTER"))
                controller.calculate();
            else if (event.getCode().toString().equals("BACK_SPACE"))
                controller.handleDelete();
        });

        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    private void addButton(GridPane grid, String text, int col, int row, String styleClass) {
        addButton(grid, text, col, row, 1, 1, styleClass);
    }

    private void addButton(GridPane grid, String text, int col, int row, int colspan, int rowspan, String styleClass) {
        Button btn = new Button(text);
        btn.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        btn.getStyleClass().add(styleClass);

        // Layout
        GridPane.setConstraints(btn, col, row, colspan, rowspan);
        GridPane.setFillWidth(btn, true);
        GridPane.setFillHeight(btn, true);
        grid.add(btn, col, row);

        // Event Handling
        if (text.matches("[0-9]") || text.equals(".")) {
            btn.setOnAction(e -> controller.handleNumber(text));
        } else if (text.matches("[+\\-*/^]")) {
            btn.setOnAction(e -> controller.handleOperator(text));
        } else if (text.equals("=")) {
            btn.setOnAction(e -> controller.calculate());
        } else if (text.equals("C")) {
            btn.setOnAction(e -> controller.handleClear());
        } else if (text.equals("DEL")) {
            btn.setOnAction(e -> controller.handleDelete());
        } else if (text.matches("sin|cos|tan|log|ln|sqrt|!")) {
            btn.setOnAction(e -> controller.handleScientific(text));
        } else if (text.equals("pi")) {
            // Handle PI
            btn.setOnAction(e -> controller.handleNumber(String.valueOf(Math.PI)));
        }

        // Size
        btn.setPrefWidth(60);
        btn.setPrefHeight(60);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
