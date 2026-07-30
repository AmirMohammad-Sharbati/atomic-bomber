package view;

import controller.ApplicationController;
import controller.ScoreboardController;
import controller.SettingController;
import javafx.animation.Transition;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import model.FilePath;
import model.Game;
import model.User;

import java.util.Optional;

public class PauseMenu extends Application {
    public Button muteButton;
    private boolean isMuted = false;
    private static GameLauncher gameLauncher;

    public static void setGameLauncher(GameLauncher gameLauncher1) {
        gameLauncher = gameLauncher1;
    }

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader();
        Pane pane = fxmlLoader.load(getClass().getResource(FilePath.PAUSE.getFilePath()));
        stage = ApplicationController.getStage();
        stage.setScene(new Scene(pane));
        stage.setResizable(false);
        stage.centerOnScreen();
        SettingController.showPageBlackAndWhite(stage);
        stage.show();
    }

    public void saveAndExit(MouseEvent mouseEvent) {
        // TODO: implement saving game.
        exitWithoutSaving(mouseEvent);
    }

    public void exitWithoutSaving(MouseEvent mouseEvent) {
        ApplicationController.getStage().close();
        Platform.exit();
        User.saveUsers();
        ScoreboardController.saveScores();
    }

    public void mute(MouseEvent mouseEvent) {
        isMuted = !isMuted;
        if (isMuted) {
            gameLauncher.setMusic(0);
            showAlert(Alert.AlertType.INFORMATION, "Mute", "The sound was successfully muted.");
            muteButton.setText("Unmute");
        } else {
            showAlert(Alert.AlertType.INFORMATION, "Sound", "Volume up successfully.");
            muteButton.setText("Mute");
        }
    }

    public void showGuide(MouseEvent mouseEvent) {
        String context = "1. You can control the plane movement with arrows or a/s/d/w keys(you can set them in setting menu).\n" +
                "2. You can shoot missile with pressing space.\n" +
                "3. R key shoots radioactive bomb and C key shoots cluster bomb.\n" +
                "4. Get free cluster bomb with control and radioactive bomb with G!!\n" +
                "5. You can go to next wave with pressing P key";
        showAlert(Alert.AlertType.INFORMATION, "Some guide for game keys", context);
    }

    public void changeMusic(MouseEvent mouseEvent) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("CONFIRMATION");
        alert.setHeaderText("Music selection");
        alert.setContentText("Select a music track to play.");

        ButtonType music1Button = new ButtonType("Music 1");
        ButtonType music2Button = new ButtonType("Music 2");
        ButtonType music3Button = new ButtonType("Music 3");
        ButtonType cancelButton = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);

        alert.getButtonTypes().setAll(music1Button, music2Button, music3Button, cancelButton);

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent()) {
            ButtonType selectedButton = result.get();
            if (selectedButton == music1Button)
                gameLauncher.setMusic(1);
            else if (selectedButton == music2Button)
                gameLauncher.setMusic(2);
            else if (selectedButton == music3Button)
                gameLauncher.setMusic(3);
        }
    }

    public void returnToGame(MouseEvent mouseEvent) {
        // TODO: implement sth for saving game and return to game with that stage.
        for (Transition transition : gameLauncher.getGame().getAnimations())
            transition.play();
    }

    public void showAlert(Alert.AlertType alertType, String headerText, String contentText) {
        Alert alert = new Alert(alertType);
        alert.setTitle(alertType.name());
        alert.setHeaderText(headerText);
        alert.setContentText(contentText);
        alert.show();
    }
}
