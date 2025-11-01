package com.example.calculator;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class HistoryStorage {

    private static final ObservableList<History> historyList = FXCollections.observableArrayList();

    public static void add(History h) {
        historyList.add(h);
    }

    public static ObservableList<History> getAll() {
        return historyList;
    }

    public static void clear() {
        historyList.clear();
    }
}

