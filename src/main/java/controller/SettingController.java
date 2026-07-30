package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import model.Game;
import model.User;
import view.GameLauncher;
import view.MainMenu;

public class SettingController {
    @FXML
    private RadioButton easy;
    @FXML
    private RadioButton normal;
    @FXML
    private RadioButton hard;
    @FXML
    private RadioButton wasdKeys;
    @FXML
    private RadioButton arrowKeys;
    @FXML
    private Button muteButton;
    private boolean isMuted = false;
    @FXML
    private Button gameColor;
    private static boolean isBlackAndWhite = false;

    @FXML
    public void initialize() {
        String muteText, blackAndWhite;
        muteText = (isMuted) ? "Unmute" : "Mute";
        blackAndWhite = (isBlackAndWhite) ? "Colorful" : "Black&White";
        muteButton.setText(muteText);
        gameColor.setText(blackAndWhite);
    }

    public void mute(ActionEvent actionEvent) {
        isMuted = !isMuted;
        if (isMuted) {
            User.getLoggedInUser().setMusicNumber(0);
            showAlert(Alert.AlertType.INFORMATION, "Mute", "The sound was successfully muted.");
            muteButton.setText("Unmute");
        } else {
            showAlert(Alert.AlertType.INFORMATION, "Sound", "Volume up successfully.");
            muteButton.setText("Mute");
        }
    }

    public void blackAndWhite(ActionEvent actionEvent) {
        isBlackAndWhite = !isBlackAndWhite;
        if (isBlackAndWhite) {
            showAlert(Alert.AlertType.INFORMATION, "black and white", "The game screen turned black and white");
            gameColor.setText("Colorful");
        } else {
            showAlert(Alert.AlertType.INFORMATION, "colorful", "The game screen was colored");
            gameColor.setText("Black&White");
        }
    }

    public static void showPageBlackAndWhite(Stage stage) {
        if (isBlackAndWhite) {
            ColorAdjust grayscale = new ColorAdjust();
            grayscale.setSaturation(-1);
            stage.getScene().getRoot().setEffect(grayscale);
        }
    }


    public void showAlert(Alert.AlertType alertType, String headerText, String contentText) {
        Alert alert = new Alert(alertType);
        alert.setTitle(alertType.name());
        alert.setHeaderText(headerText);
        alert.setContentText(contentText);
        alert.show();
    }

    public void movementKeys(ActionEvent actionEvent) {
        GameLauncher.setIsArrowKey(arrowKeys.isSelected());
    }

    public void returnToMainMenu(MouseEvent mouseEvent) throws Exception {
        new MainMenu().start(ApplicationController.getStage());
    }

    public void setHardshipLevel(ActionEvent actionEvent) {
        if (easy.isSelected())
            Game.setHardship(1);
        else if (normal.isSelected())
            Game.setHardship(2);
        else if (hard.isSelected())
            Game.setHardship(3);
    }
}
