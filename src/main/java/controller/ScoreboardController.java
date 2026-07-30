package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.beans.property.SimpleIntegerProperty;
import model.JsonSaving;
import model.Score;
import view.MainMenu;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ScoreboardController {
    @FXML
    private TableColumn<Score, Integer> rankColumns;
    @FXML
    private TableView<Score> scoreTable;
    @FXML
    private TableColumn<Score, String> usernameColumn;
    @FXML
    private TableColumn<Score, Integer> killColumn;
    @FXML
    private TableColumn<Score, Double> accuracyColumn;
    @FXML
    private TableColumn<Score, Integer> withHardshipRankColumn;
    @FXML
    private TableColumn<Score, Integer> lastWaveColumn;
    private ObservableList<Score> scoreList;
    private static ArrayList<Score> scores = new ArrayList<>();

    @FXML
    public void initialize() {
        usernameColumn.setCellValueFactory(new PropertyValueFactory<>("username"));
        killColumn.setCellValueFactory(new PropertyValueFactory<>("kills"));
        accuracyColumn.setCellValueFactory(new PropertyValueFactory<>("accuracy"));
        withHardshipRankColumn.setCellValueFactory(new PropertyValueFactory<>("killsWithHardship"));
        lastWaveColumn.setCellValueFactory(new PropertyValueFactory<>("wave"));

        rankColumns.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getTableView().getItems().indexOf(cellData.getValue()) + 1).asObject());
        // Load scores from the Scoreboard
        loadScores();
        scoreList = FXCollections.observableArrayList(scores);
        scoreTable.setItems(scoreList);

        sortByKills();
        colorTopThreeRows();
    }

    @FXML
    private void sortByKills() {
        List<Score> sortedList = scores.stream()
                .sorted(Comparator.comparingInt(Score::getKills)
                        .thenComparingInt(Score::getWave).reversed())
                .collect(Collectors.toList());
        scoreList.setAll(sortedList);
        colorTopThreeRows();
    }

    @FXML
    private void sortByAccuracy() {
        List<Score> sortedList = scores.stream()
                .sorted(Comparator.comparingDouble(Score::getAccuracy).reversed())
                .collect(Collectors.toList());
        scoreList.setAll(sortedList);
        colorTopThreeRows();
    }

    @FXML
    private void sortByHardship() {
        List<Score> sortedList = scores.stream()
                .sorted(Comparator.comparingInt(Score::getKillsWithHardship).reversed())
                .collect(Collectors.toList());
        scoreList.setAll(sortedList);
        colorTopThreeRows();
    }

    public static void saveScores() {
        JsonSaving.saveScores(scores);
    }

    public static void loadScores() {
        scores = JsonSaving.loadScores();
    }

    public static void addScore(Score score) {
        scores.add(score);
        saveScores();
    }

    private void colorTopThreeRows() {
        scoreTable.setRowFactory(tv -> new TableRow<Score>() {
            @Override
            protected void updateItem(Score item, boolean empty) {
                super.updateItem(item, empty);
                if (item == null || getIndex() >= 3)
                    setStyle("");
                else if (getIndex() == 0)
                    setStyle("-fx-background-color: gold;");
                else if (getIndex() == 1)
                    setStyle("-fx-background-color: silver;");
                else if (getIndex() == 2)
                    setStyle("-fx-background-color: brown;");
            }
        });
    }

    public void returnToMainMenu(ActionEvent actionEvent) throws Exception {
        new MainMenu().start(ApplicationController.getStage());
    }
}
