package com.example.calculator;

import java.time.LocalDateTime;

public class History {
    private int id;
    private int userId;
    private String calculationType; // "I", "V", "R"
    private double input1Value;
    private String input1Unit;
    private double input2Value;
    private String input2Unit;
    private double resultValue;
    private String resultUnit;
    private String formulaUsed;
    private LocalDateTime calculationDate;

    public History(int userId, String calculationType,
                              double input1Value, String input1Unit,
                              double input2Value, String input2Unit,
                              double resultValue, String resultUnit,
                              String formulaUsed) {
        this.userId = userId;
        this.calculationType = calculationType;
        this.input1Value = input1Value;
        this.input1Unit = input1Unit;
        this.input2Value = input2Value;
        this.input2Unit = input2Unit;
        this.resultValue = resultValue;
        this.resultUnit = resultUnit;
        this.formulaUsed = formulaUsed;
        this.calculationDate = LocalDateTime.now();
    }

    // Геттеры
    public int getId() { return id; }
    public int getUserId() { return userId; }
    public String getCalculationType() { return calculationType; }
    public double getInput1Value() { return input1Value; }
    public String getInput1Unit() { return input1Unit; }
    public double getInput2Value() { return input2Value; }
    public String getInput2Unit() { return input2Unit; }
    public double getResultValue() { return resultValue; }
    public String getResultUnit() { return resultUnit; }
    public String getFormulaUsed() { return formulaUsed; }
    public LocalDateTime getCalculationDate() { return calculationDate; }

    // Сеттеры
    public void setId(int id) { this.id = id; }
    public void setCalculationDate(LocalDateTime date) { this.calculationDate = date; }
}
