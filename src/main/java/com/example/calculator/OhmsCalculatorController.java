package com.example.calculator;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class OhmsCalculatorController {

    @FXML private VBox choiceContainer;
    @FXML private VBox formContainer;

    private String currentMeasure;

    @FXML
    private void initialize() {
        formContainer.getChildren().clear();
    }

    @FXML
    private void calculateCurrent() {
        showCalculationForm("I", "Ток (I)", "V", "R");
    }

    @FXML
    private void calculateVoltage() {
        showCalculationForm("V", "Напряжение (V)", "I", "R");
    }

    @FXML
    private void calculateResistance() {
        showCalculationForm("R", "Сопротивление (R)", "V", "I");
    }

    @FXML
    protected void onBackButtonClick() {
        App.getInstance().switchToMenu();
    }


    private void showCalculationForm(String measure, String title, String param1, String param2) {
        currentMeasure = measure;

        try {
            formContainer.getChildren().clear();
            GridPane form = createCalculationForm(measure, title, param1, param2);
            formContainer.getChildren().add(form);
        } catch (Exception e) {
            e.printStackTrace();
            showError("Ошибка создания формы");
        }
    }

    private GridPane createCalculationForm(String measure, String title, String param1, String param2) {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(15);
        grid.setAlignment(Pos.CENTER);

        Label titleLabel = new Label("Расчет " + title);
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        GridPane.setColumnSpan(titleLabel, 3);
        grid.add(titleLabel, 0, 0);

        Label label1 = new Label(param1 + ":");
        label1.setStyle("-fx-font-size: 14px;");
        grid.add(label1, 0, 1);

        TextField field1 = new TextField();
        field1.setPromptText("Введите " + param1);
        field1.setPrefWidth(150);
        grid.add(field1, 1, 1);

        ComboBox<String> combo1 = createMeasurementComboBox(param1);
        grid.add(combo1, 2, 1);

        Label label2 = new Label(param2 + ":");
        label2.setStyle("-fx-font-size: 14px;");
        grid.add(label2, 0, 2);

        TextField field2 = new TextField();
        field2.setPromptText("Введите " + param2);
        field2.setPrefWidth(150);
        grid.add(field2, 1, 2);

        ComboBox<String> combo2 = createMeasurementComboBox(param2);
        grid.add(combo2, 2, 2);

        Button calcBtn = new Button("Рассчитать");
        calcBtn.setOnAction(e -> calculate(measure, field1, combo1, field2, combo2));
        GridPane.setColumnSpan(calcBtn, 3);
        grid.add(calcBtn, 0, 3);

        Button backBtn = new Button("назад");
        backBtn.setOnAction(e -> {
            formContainer.getChildren().clear();
            currentMeasure = null;
        });
        grid.add(backBtn, 0, 4);

        return grid;

    }

    private ComboBox<String> createMeasurementComboBox(String parameter) {
        ComboBox<String> combo = new ComboBox<>();
        combo.setPrefWidth(100);

        switch (parameter) {
            case "V":
                combo.getItems().addAll("В", "мВ");
                break;
            case "I":
                combo.getItems().addAll("А", "мА");
                break;
            case "R":
                combo.getItems().addAll("Ом", "кОм", "мОм");
                break;
        }
        combo.setValue(combo.getItems().getFirst());
        return combo;
    }

    private void calculate(String measure, TextField field1, ComboBox<String> combo1,
                           TextField field2, ComboBox<String> combo2) {
        try {
            double val1 = Double.parseDouble(field1.getText());
            double val2 = Double.parseDouble(field2.getText());

            String unit1 = combo1.getValue();
            String unit2 = combo2.getValue();

            double result = 0;
            String resultUnit = "";
            String formulaUsed = "";

            double baseValue1 = convertToBase(val1, unit1);
            double baseValue2 = convertToBase(val2, unit2);

            switch (measure) {
                case "I":
                    result = val1 / val2;
                    resultUnit = "А";
                    formulaUsed = "I = V / R";
                    break;
                case "V":
                    result = val1 * val2;
                    resultUnit = "В";
                    formulaUsed = "V = I * R";
                    break;
                case "R":
                    result = val1 / val2;
                    resultUnit = "Ом";
                    formulaUsed = "R = V / I";
                    break;
            }

            UserService userService = UserService.getInstance();
            if (userService.isUserLoggedIn()) {
                userService.saveCalculation(measure, val1, unit1, val2, unit2,
                        result, resultUnit, formulaUsed);
            }

            showResult("Результат: " + String.format("%.4f", result) + " " + resultUnit);
        } catch (NumberFormatException e) {
            showError("Введите корректные числа.");
        } catch (Exception e) {
            showError("Ошибка расчета: " + e.getMessage());
        }
    }

    private double convertToBase(double value, String unit) {
        switch (unit) {
            case "мВ": return value / 1000;
            case "кОм": return value * 1000;
            case "мОм": return value / 1000;
            case "мА": return value / 1000;
            default: return value;
        }
    }

    private void showError(String message){
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Ошибка!");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showResult(String message){
        Alert alert = new Alert(Alert.AlertType.INFORMATION );
        alert.setTitle("Результат расчета");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}
