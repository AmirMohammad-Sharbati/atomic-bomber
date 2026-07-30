package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.DragEvent;
import javafx.scene.input.MouseEvent;
import javafx.stage.FileChooser;
import model.FilePath;
import model.User;
import view.MainMenu;

import java.io.File;

public class AvatarController {
    @FXML
    private ImageView avatarImage;

    public void initialize() {
        avatarImage.setImage(new Image(User.getLoggedInUser().getAvatarImagePath()));
    }

    @FXML // The third mode of choosing avatar : Select of desired file by user.
    private void selectOfDesiredFile() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Choose Avatar Image");
        fileChooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg"));
        File selectedFile = fileChooser.showOpenDialog(null);
        if (selectedFile != null)
            setAvatarImage(selectedFile.toURI().toString());
    }

    // The second mode of choosing avatar : Four methods for choosing four avatars among the images in the app.
    public void selectAvatar1(MouseEvent mouseEvent) {
        setAvatarImage(FilePath.AVATAR1.getFilePath());
    }

    public void selectAvatar2(MouseEvent mouseEvent) {
        setAvatarImage(FilePath.AVATAR2.getFilePath());
    }

    public void selectAvatar3(MouseEvent mouseEvent) {
        setAvatarImage(FilePath.AVATAR3.getFilePath());
    }

    public void selectAvatar4(MouseEvent mouseEvent) {
        setAvatarImage(FilePath.AVATAR4.getFilePath());
    }

    // The fourth mode of choosing avatar : Determining the avatar by dragging and dropping the desired file by the user.
    public void setAvatarWithDropping(DragEvent dragEvent) throws Exception {
        File file = dragEvent.getDragboard().getFiles().get(0); // Get the dragged file
        String fileName = file.getName().toLowerCase();
        if (fileName.endsWith(".png") || fileName.endsWith(".jpg") || fileName.endsWith("jpeg"))
            setAvatarImage(file.toURI().toString());
        else
            showAlert(Alert.AlertType.ERROR, "File error!", "The file you selected is not a image. You can only choose files with png, jpg, and jpeg extensions.");
        dragEvent.consume();
    }

    public void showAlert(Alert.AlertType alertType, String headerText, String contentText) {
        Alert alert = new Alert(alertType);
        alert.setTitle(alertType.name());
        alert.setHeaderText(headerText);
        alert.setContentText(contentText);
        alert.show();
    }

    public void returnToMainMenu(MouseEvent mouseEvent) throws Exception {
        new MainMenu().start(ApplicationController.getStage());
    }

    public void setAvatarImage(String imagePath) {
        showAlert(Alert.AlertType.INFORMATION, "Change Avatar", "Your avatar has been successfully changed.");
        avatarImage.setImage(new Image(imagePath));
        User.getLoggedInUser().setAvatarImage(imagePath);
    }
}
