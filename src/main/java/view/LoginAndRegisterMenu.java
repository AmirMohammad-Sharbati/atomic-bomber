package view;

import controller.ApplicationController;
import controller.ScoreboardController;
import controller.SettingController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import model.FilePath;
import model.Game;
import model.User;

public class LoginAndRegisterMenu extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        User.loadUsers();
        ScoreboardController.loadScores();
        stage.getIcons().add(new Image(getClass().getResource(FilePath.TANK.getFilePath()).toExternalForm()));

        FXMLLoader fxmlLoader = new FXMLLoader();
        Pane pane = fxmlLoader.load(LoginAndRegisterMenu.class.getResource(FilePath.LOGIN.getFilePath()));
        ApplicationController.setStage(stage);

        stage.setResizable(false);
        stage.centerOnScreen();
        stage.setScene(new Scene(pane));
        SettingController.showPageBlackAndWhite(stage);
        stage.show();

        stage.setOnCloseRequest(event -> {
            User.saveUsers();
            ScoreboardController.saveScores();
        }); // saving users at the end
    }
}
