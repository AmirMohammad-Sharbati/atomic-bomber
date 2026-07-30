package controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import model.User;
import view.GameLauncher;
import view.MainMenu;

import java.util.Random;
import java.util.regex.Pattern;

public class LoginAndRegisterController {
    @FXML
    private Label welcomeText;
    @FXML
    private TextField username;
    @FXML
    private PasswordField password;

    @FXML
    public void initialize() {
        username.textProperty().addListener((observable, oldValue, newValue) -> welcomeText.setText("Welcome " + username.getText()));
    }

    public void login(MouseEvent mouseEvent) throws Exception {
        String usernameString = username.getText();
        String passwordString = password.getText();
        if (usernameString.isEmpty() || passwordString.isEmpty())
            showAlert(Alert.AlertType.WARNING, "warning!", "Please complete the required items first.");
        else if (!User.isExistUser(usernameString))
            showAlert(Alert.AlertType.WARNING, "Login warning!", "You have not registered before, please register first.");
        else if (!(User.getUserByUsername(usernameString).getPassword().equals(passwordString)))
            showAlert(Alert.AlertType.WARNING, "Password warning!", "Your password is wrong.");
        else {
            User.setLoggedInUser(User.getUserByUsername(usernameString));
            new MainMenu().start(ApplicationController.getStage());
        }
    }

    public void register(MouseEvent mouseEvent) {
        String usernameString = username.getText();
        String passwordString = password.getText();
        if (usernameString.isEmpty() || passwordString.isEmpty())
            showAlert(Alert.AlertType.WARNING, "warning!", "Please complete the required items first.");
        else if (User.isExistUser(usernameString))
            showAlert(Alert.AlertType.WARNING, "Register warning!", "You are already registered.");
        else if (!(Pattern.compile("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{8,}$").matcher(passwordString).matches()))
            showAlert(Alert.AlertType.WARNING, "Weak password!", "A strong password must contain at least 8 characters, " +
                    "one English lowercase letter, one uppercase English letter and one number.");
        else {
            int avatarNumber = new Random().nextInt(4) + 1;
            String imagePath = "/Images/Avatar/avatar" + avatarNumber + ".png";
            new User(usernameString, passwordString, imagePath);
            showAlert(Alert.AlertType.INFORMATION, "Registration Successful!", "You have successfully registered");
        }
    }

    public void guestLogin(MouseEvent mouseEvent) throws Exception {
        new GameLauncher(null).start(ApplicationController.getStage());
    }

    public void showAlert(Alert.AlertType alertType, String headerText, String contentText) {
        Alert alert = new Alert(alertType);
        alert.setTitle(alertType.name());
        alert.setHeaderText(headerText);
        alert.setContentText(contentText);
        alert.show();
    }

    public void exit(MouseEvent mouseEvent) {
        ApplicationController.getStage().close();
        // Terminate the JavaFX application
        Platform.exit();
    }
}
