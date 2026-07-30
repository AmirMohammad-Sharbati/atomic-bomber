package view;

import controller.ApplicationController;
import controller.ScoreboardController;
import controller.SettingController;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import model.FilePath;
import model.Game;
import model.User;

public class MainMenu extends Application {
    @FXML
    private ImageView avatarImage;
    @FXML
    private Label username;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        menusController(FilePath.MENUS);
    }

    public void initialize() {
        User user = User.getLoggedInUser();
        username.setText(user.getUsername());
        avatarImage.setImage(new Image(user.getAvatarImagePath()));
    }

    public void menusController(FilePath filePath) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader();
        Pane pane = fxmlLoader.load(MainMenu.class.getResource(filePath.getFilePath()));
        Stage stage = ApplicationController.getStage();
        stage.setScene(new Scene(pane));
        stage.setResizable(false);
        stage.centerOnScreen();
        SettingController.showPageBlackAndWhite(stage);
        stage.show();
    }

    public void profileController(MouseEvent mouseEvent) throws Exception {
        menusController(FilePath.PROFILE);
    }

    public void avatarController(MouseEvent mouseEvent) throws Exception {
        menusController(FilePath.AVATAR);
    }

    public void scoreboardController(MouseEvent mouseEvent) throws Exception {
        menusController(FilePath.SCOREBOARD);
    }

    public void settingsController(MouseEvent mouseEvent) throws Exception {
        menusController(FilePath.SETTINGS);
    }

    public void gameController(MouseEvent mouseEvent) throws Exception {
        new GameLauncher(User.getLoggedInUser()).start(ApplicationController.getStage());
    }

    public void savedGameController(MouseEvent mouseEvent) {

    }

    public void returnToLogin(MouseEvent mouseEvent) throws Exception {
        menusController(FilePath.LOGIN);
    }

    public void exit(MouseEvent mouseEvent) {
        ApplicationController.getStage().close();
        Platform.exit();
        User.saveUsers();
        ScoreboardController.saveScores();
    }
}
