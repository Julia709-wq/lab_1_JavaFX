package com.example.calculator;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class App extends Application {
    private Stage primaryStage;
    private Scene authScene;
    private Scene registerScene;
    private Scene menuScene;
    private Scene ohmScene;
    private Scene historyScene;
    private Scene resistance_calcScene;
    private static App instance;

    public App() {
    }

    public void start(Stage stage) throws Exception {
        instance = this;
        this.primaryStage = stage;
        FXMLLoader LoginLoader = new FXMLLoader(App.class.getResource("login.fxml"));
        Parent loginRoot = LoginLoader.load();
        this.authScene = new Scene(loginRoot, 400,400);

        FXMLLoader RegisterLoader = new FXMLLoader(App.class.getResource("register.fxml"));
        this.registerScene = new Scene(RegisterLoader.load(), 400, 400);

        FXMLLoader MenuLoader = new FXMLLoader(App.class.getResource("menu.fxml"));
        this.menuScene = new Scene(MenuLoader.load(), 400, 400);

        FXMLLoader OhmLoader = new FXMLLoader(App.class.getResource("ohmsCalculator.fxml"));
        this.ohmScene = new Scene(OhmLoader.load(), 400, 400);

        FXMLLoader historyLoader = new FXMLLoader(App.class.getResource("history.fxml"));
        this.historyScene = new Scene(historyLoader.load(), 600, 400);
        HistoryController historyController = historyLoader.getController();
        historyController.setHistoryData(HistoryStorage.getAll());

        stage.setTitle("Калькулятор - Вход");
        stage.setScene(authScene);
        stage.show();
    }

    public void switchToLogin() {
        primaryStage.setTitle("Калькулятор - Вход");
        primaryStage.setScene(authScene);
    }

    public void switchToRegister() {
        primaryStage.setTitle("Калькулятор - Регистрация");
        primaryStage.setScene(registerScene);
    }

    public void switchToMenu() {
        primaryStage.setTitle("Калькулятор - Меню");
        primaryStage.setScene(menuScene);
    }

    public void switchToOhm() {
        primaryStage.setTitle("Калькулятор Ома");
        primaryStage.setScene(ohmScene);
    }

    public static App getInstance() {
        return instance;
    }

    public void switchToHistory() {
        primaryStage.setTitle("Калькулятор - История расчетов");
        primaryStage.setScene(historyScene);
    }

    public static void main(String[] args) {
        launch();
    }
}