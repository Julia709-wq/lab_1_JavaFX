//package com.example.calculator;
//
//import javafx.fxml.FXML;
//import javafx.scene.control.TableColumn;
//import javafx.scene.control.TableView;
//import javafx.scene.control.cell.PropertyValueFactory;
//import java.util.List;
//
//public class HistoryController {
//
//    @FXML private TableView<History> historyTable;
//    @FXML private TableColumn<History, String> typeColumn;
//    @FXML private TableColumn<History, String> inputsColumn;
//    @FXML private TableColumn<History, String> resultColumn;
//    @FXML private TableColumn<History, String> dateColumn;
//
//    private UserService userService;
//
//    @FXML
//    private void initialize() {
//        userService = UserService.getInstance();
//
//        // Настройка колонок таблицы
//        typeColumn.setCellValueFactory(new PropertyValueFactory<>("calculationType"));
//        inputsColumn.setCellValueFactory(cellData -> {
//            History calc = cellData.getValue();
//            return javafx.beans.binding.Bindings.format("%.2f %s, %.2f %s",
//                    calc.getInput1Value(), calc.getInput1Unit(),
//                    calc.getInput2Value(), calc.getInput2Unit());
//        });
//        resultColumn.setCellValueFactory(cellData -> {
//            History calc = cellData.getValue();
//            return javafx.beans.binding.Bindings.format("%.4f %s",
//                    calc.getResultValue(), calc.getResultUnit());
//        });
//        dateColumn.setCellValueFactory(new PropertyValueFactory<>("calculationDate"));
//
//        loadHistory();
//    }
//
//    private void loadHistory() {
//        if (userService.isUserLoggedIn()) {
//            List<History> history = userService.getCurrentUserHistory();
//            historyTable.getItems().setAll(history);
//        }
//    }
//
//    @FXML
//    private void handleBack() {
//        App.getInstance().switchToOhm();
//    }
//
//    @FXML
//    private void handleRefresh() {
//        loadHistory();
//    }
//}

package com.example.calculator;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.*;

public class HistoryController {

    @FXML private TableView<History> historyTable;
    @FXML private TableColumn<History, String> colDate;
    @FXML private TableColumn<History, String> colType;
    @FXML private TableColumn<History, String> colInput1;
    @FXML private TableColumn<History, String> colInput2;
    @FXML private TableColumn<History, String> colResult;
    @FXML private TableColumn<History, String> colFormula;

    private ObservableList<History> historyList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colDate.setCellValueFactory(h -> new javafx.beans.property.SimpleStringProperty(
                h.getValue().getCalculationDate().toString()));
        colType.setCellValueFactory(h -> new javafx.beans.property.SimpleStringProperty(
                h.getValue().getCalculationType()));
        colInput1.setCellValueFactory(h -> new javafx.beans.property.SimpleStringProperty(
                h.getValue().getInput1Value() + " " + h.getValue().getInput1Unit()));
        colInput2.setCellValueFactory(h -> new javafx.beans.property.SimpleStringProperty(
                h.getValue().getInput2Value() + " " + h.getValue().getInput2Unit()));
        colResult.setCellValueFactory(h -> new javafx.beans.property.SimpleStringProperty(
                h.getValue().getResultValue() + " " + h.getValue().getResultUnit()));
        colFormula.setCellValueFactory(h -> new javafx.beans.property.SimpleStringProperty(
                h.getValue().getFormulaUsed()));

        historyTable.setItems(historyList);
    }

    public void setHistoryData(ObservableList<History> data) {
        historyList.setAll(data);
    }

    @FXML
    private void onBack() {
        App.getInstance().switchToMenu();
    }

    @FXML
    private void onClear() {
        historyList.clear();
        // можно также очистить из БД, если нужно
    }
}
