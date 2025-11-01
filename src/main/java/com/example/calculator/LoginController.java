package com.example.calculator;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Button loginButton;
    @FXML private Label errorLabel;

    private UserService userService;

    @FXML
    private void initialize() {
        userService = UserService.getInstance();
        errorLabel.setVisible(false);
    }

    @FXML
    protected void onLoginButtonClick() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            showError("Введите логин и пароль");
            return;
        }
        boolean authenticated = userService.authenticateUser(username, password);

        if (authenticated) {
            showError(""); // Очищаем ошибку
            System.out.println("Пользователь " + username + " успешно авторизован");
            App.getInstance().switchToMenu();
        } else {
            showError("Неверный логин или пароль!");
        }
    }

    @FXML
    private void switchToRegister() {
        App.getInstance().switchToRegister();
    }

    private void showError(String message) {
        if (message.isEmpty()) {
            errorLabel.setVisible(false);
        } else {
            errorLabel.setText(message);
            errorLabel.setVisible(true);
        }
    }
}
