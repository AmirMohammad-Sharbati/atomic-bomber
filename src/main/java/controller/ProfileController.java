package controller;

import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import model.User;
import view.LoginAndRegisterMenu;
import view.MainMenu;

import java.util.regex.Pattern;

public class ProfileController {
    public TextField newUsername;
    public TextField newPassword;

    public void changeUsernameAndPassword(MouseEvent mouseEvent) {
        String newUsernameStr = newUsername.getText();
        String newPasswordStr = newPassword.getText();
        if (User.isExistUser(newUsernameStr))
            showAlert(Alert.AlertType.WARNING, "Invalid username!", "A user with this name already exists. ");
        else if (!newPasswordStr.isEmpty() && !(Pattern.compile("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{8,}$").matcher(newPasswordStr).matches()))
            showAlert(Alert.AlertType.WARNING, "Weak Password!", "A strong password must contain at least 8 characters, " +
                    "one English lowercase letter, one uppercase English letter and one number.");
        else {
            User user = User.getLoggedInUser();
            if (!newUsernameStr.isEmpty())
                user.setUsername(newUsernameStr);
            if (!newPasswordStr.isEmpty())
                user.setPassword(newPasswordStr);
            showAlert(Alert.AlertType.INFORMATION, "Changes Saved", "Your information has been successfully saved.");
        }
    }

    public void avatarMenu(MouseEvent mouseEvent) throws Exception {
        new MainMenu().avatarController(mouseEvent);
    }

    public void returnFromProfileToMainMenu(MouseEvent mouseEvent) throws Exception {
        new MainMenu().start(ApplicationController.getStage());
    }

    public void deleteAccount(MouseEvent mouseEvent) throws Exception {
        logOut(mouseEvent);
        showAlert(Alert.AlertType.INFORMATION, "Delete Account.", "Your account has been successfully deleted.");
        User.getLoggedInUser().deleteAccount();
    }

    public void logOut(MouseEvent mouseEvent) throws Exception {
        new LoginAndRegisterMenu().start(ApplicationController.getStage());
    }

    public void showAlert(Alert.AlertType alertType, String headerText, String contentText) {
        Alert alert = new Alert(alertType);
        alert.setTitle(alertType.name());
        alert.setHeaderText(headerText);
        alert.setContentText(contentText);
        alert.show();
    }
}
