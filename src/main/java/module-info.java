module com.example.calculator {
    requires javafx.controls;
    requires javafx.fxml;
    requires jbcrypt;
    requires java.sql;


    opens com.example.calculator to javafx.fxml;
    exports com.example.calculator;
}