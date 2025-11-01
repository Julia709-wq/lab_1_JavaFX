package com.example.calculator;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class RegisterController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private Label errorLabel;
    @FXML private Button registerButton;

    private UserService userService;

    @FXML
    private void initialize() {
        userService = UserService.getInstance();
        errorLabel.setText("");
    }

    @FXML
    private void handleRegister() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();
        String confirmPassword = confirmPasswordField.getText();

        if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            errorLabel.setText("Все поля должны быть заполнены!");
            return;
        }

        if (!password.equals(confirmPassword)) {
            errorLabel.setText("Пароли не совпадают!");
            return;
        }

//        if (password.length() < 6) {
//            errorLabel.setText("Пароль должен содержать минимум 6 символов!");
//            return;
//        }

        // Здесь должна быть логика регистрации
        // Например, сохранение в базу данных

        boolean success = userService.registerUser(username, password);

        if (success) {
            showSuccess("Регистрация успешна!");
            new java.util.Timer().schedule(
                    new java.util.TimerTask() {
                        @Override
                        public void run() {
                            javafx.application.Platform.runLater(() -> {
                                App.getInstance().switchToLogin();
                            });
                        }
                    },
                    2000
            );
        } else {
            showError("Пользователь с таким логином уже существует!");
        }
    }

    @FXML
    private void handleCancel() {
        // Переключаемся на окно входа
        App.getInstance().switchToLogin();
    }

    private void showError(String message) {
        errorLabel.setStyle("-fx-text-fill: red;");
        errorLabel.setText(message);
    }

    private void showSuccess(String message) {
        errorLabel.setStyle("-fx-text-fill: green;");
        errorLabel.setText(message);
    }

}