package ui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import java.net.URL;

public class MainFX extends Application {

    @Override
    public void start(Stage stage) {
        try {
            // RELATIVE PATH: This looks inside the 'resources' folder
            String fxmlPath = "/ui/LoginScreen.fxml";
            URL resource = getClass().getResource(fxmlPath);

            if (resource == null) {
                // If the first path fails, check if the folder is actually 'view' or similar
                System.err.println("Attempting fallback path...");
                resource = getClass().getResource("/view/LoginScreen.fxml");
            }

            if (resource == null) {
                showFatalError("Resource Missing",
                        "Path not found: " + fxmlPath + "\n\n" +
                                "INSTRUCTION FOR FRIEND:\n" +
                                "1. Right-click 'resources' folder -> Mark Directory as -> Resources Root.\n" +
                                "2. Go to Build -> Rebuild Project.");
                return;
            }

            // Using the resource URL directly ensures it works on any machine
            Parent root = FXMLLoader.load(resource);
            Scene scene = new Scene(root);

            stage.setTitle("GearRent Pro - Security Login");
            stage.setScene(scene);
            stage.setResizable(false);
            stage.centerOnScreen();
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
            showFatalError("Startup Error", e.toString());
        }
    }

    private void showFatalError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText("Critical Loading Error");
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}