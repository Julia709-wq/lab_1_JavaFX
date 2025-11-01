package com.example.calculator;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DBManager {
    private static final String URL = "jdbc:postgresql://localhost:5432/postgres";
    private static final String USERNAME = "postgres";
    private static final String PASSWORD = "0";

    private static DBManager instance;
    private Connection connection;

    private DBManager() {
        try {
            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Подключение к БД установлено");
        } catch (SQLException e) {
            System.err.println("Ошибка подключения к БД: " + e.getMessage());
        }
    }

    public static DBManager getInstance() {
        if (instance == null) {
            instance = new DBManager();
        }
        return instance;
    }

    public boolean registerUser(String username, String passwordHash) {
        String sql = "INSERT INTO users (username, password_hash) VALUES (?, ?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, username);
            stmt.setString(2, passwordHash);

            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) { // Duplicate entry
                System.out.println("Пользователь уже существует: " + username);
            } else {
                e.printStackTrace();
            }
            return false;
        }
    }

    public User findUserByUsername(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password_hash")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean saveCalculation(History calculation) {
        String sql = "INSERT INTO calculation_history " +
                "(user_id, calculation_type, input1_value, input1_unit, " +
                "input2_value, input2_unit, result_value, result_unit, formula_used) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, calculation.getUserId());
            stmt.setString(2, calculation.getCalculationType());
            stmt.setDouble(3, calculation.getInput1Value());
            stmt.setString(4, calculation.getInput1Unit());
            stmt.setDouble(5, calculation.getInput2Value());
            stmt.setString(6, calculation.getInput2Unit());
            stmt.setDouble(7, calculation.getResultValue());
            stmt.setString(8, calculation.getResultUnit());
            stmt.setString(9, calculation.getFormulaUsed());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<History> getUserCalculationHistory(int userId) {
        List<History> history = new ArrayList<>();
        String sql = "SELECT * FROM calculation_history WHERE user_id = ? ORDER BY calculation_date DESC";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                History calc = new History(
                        rs.getInt("user_id"),
                        rs.getString("calculation_type"),
                        rs.getDouble("input1_value"),
                        rs.getString("input1_unit"),
                        rs.getDouble("input2_value"),
                        rs.getString("input2_unit"),
                        rs.getDouble("result_value"),
                        rs.getString("result_unit"),
                        rs.getString("formula_used")
                );
                calc.setId(rs.getInt("id"));
                calc.setCalculationDate(rs.getTimestamp("calculation_date").toLocalDateTime());
                history.add(calc);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return history;
    }

    public Connection getConnection() {
        return connection;
    }
}
