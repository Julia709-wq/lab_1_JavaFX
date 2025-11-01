package com.example.calculator;
import org.mindrot.jbcrypt.BCrypt;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserService {
    private Map<String, User> users = new HashMap<>();
    private User currentUser; // Текущий авторизованный пользователь
    private DBManager dbManager;
    private static UserService instance;

    private UserService() {
        dbManager = DBManager.getInstance();
    }

    public static UserService getInstance() {
        if (instance == null) {
            instance = new UserService();
        }
        return instance;
    }

    public boolean registerUser(String username, String password) {
        // Проверяем, не существует ли уже пользователь
        if (dbManager.findUserByUsername(username) != null) {
            return false; // Пользователь уже существует
        }

        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
        User user = new User(username, hashedPassword);
        users.put(username.toLowerCase(), user);

        boolean success = dbManager.registerUser(username, hashedPassword);

        if (success) {
            System.out.println("Пользователь зарегистрирован: " + username);
        }

        return success;
    }

    // аутентификация
    public boolean authenticateUser(String username, String password) {
        User user = dbManager.findUserByUsername(username);
        if (user == null) {
            return false; // Пользователь не найден
        }
        boolean authenticated = BCrypt.checkpw(password, user.getPasswordHash());
        if (authenticated) {
            currentUser = user; // Сохраняем текущего пользователя
            System.out.println("Авторизован пользователь: " + username + " (ID: " + user.getId() + ")");
        }

        return authenticated;
    }

    public boolean saveCalculation(String calculationType,
                                   double input1Value, String input1Unit,
                                   double input2Value, String input2Unit,
                                   double resultValue, String resultUnit,
                                   String formulaUsed) {
        if (currentUser == null) {
            System.out.println("Пользователь не авторизован");
            return false;
        }

        History calculation = new History(
                currentUser.getId(), calculationType,
                input1Value, input1Unit,
                input2Value, input2Unit,
                resultValue, resultUnit,
                formulaUsed
        );

        boolean saved = dbManager.saveCalculation(calculation);
        if (saved) {
            System.out.println("Расчет сохранен в историю");
        }

        return saved;
    }

    private boolean checkPassword(String plainPassword, String hashedPassword) {
        try {
            return BCrypt.checkpw(plainPassword, hashedPassword);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean userExists(String username) {
        return users.containsKey(username.toLowerCase());
    }

    public List<History> getCurrentUserHistory() {
        if (currentUser == null) {
            return new ArrayList<>();
        }
        return dbManager.getUserCalculationHistory(currentUser.getId());
    }

    public User getCurrentUser() { return currentUser; }
    public boolean isUserLoggedIn() { return currentUser != null; }
    public void logout() {
        currentUser = null;
    }
}


