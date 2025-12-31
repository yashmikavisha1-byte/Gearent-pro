package ui;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Dashboard {

    public static void show(Stage stage) {

        Label label = new Label("Welcome to GearRent Pro Dashboard");

        StackPane root = new StackPane(label);
        Scene scene = new Scene(root, 600, 400);

        stage.setTitle("Dashboard");
        stage.setScene(scene);
        stage.show();
    }
}
