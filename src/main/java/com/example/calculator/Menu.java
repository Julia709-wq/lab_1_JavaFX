package com.example.calculator;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class Menu {

    @FXML private Label welcomeLabel;

    @FXML
    private void initialize() {
        UserService userService = UserService.getInstance();
        if (userService.isUserLoggedIn()) {
            String username = userService.getCurrentUser().getUsername();
            welcomeLabel.setText("Добро пожаловать, " + username + "!");
        }
    }

    @FXML
    protected void onOhmButtonClick() {
        App.getInstance().switchToOhm();
    }

    @FXML
    protected void onOtherButtonClick() {

    }

    @FXML
    protected void onBackButtonClick() {
        App.getInstance().switchToLogin();
    }

    @FXML
    protected void onHistoryButtonClick() {
        App.getInstance().switchToHistory();
    }

}