package ui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class LoginScreen {

    public void start(Stage stage) {
        try {
            // NOTE: Ensure you have a file named LoginForm.fxml in your /view or /ui resources folder
            Parent root = FXMLLoader.load(getClass().getResource("/view/LoginForm.fxml"));

            stage.setTitle("GearRent Pro - Login");
            stage.setScene(new Scene(root));
            stage.centerOnScreen();
            stage.show();

        } catch (IOException e) {
            System.err.println("Error: Could not load LoginForm.fxml. Verify the file path is correct.");
            e.printStackTrace();
        }
    }
}