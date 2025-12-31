package controller;

import util.DBConnection;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginController {

    @FXML private TextField txtUsername;
    @FXML private PasswordField txtPassword;
    @FXML private Label lblMessage; // Maps to the red label in FXML

    /**
     * Authenticates user and displays red error text on the screen if failed.
     */
    @FXML
    void handleLogin(ActionEvent event) {
        String username = txtUsername.getText();
        String password = txtPassword.getText();

        // Clear previous messages
        lblMessage.setText("");

        if (username.isEmpty() || password.isEmpty()) {
            lblMessage.setText("Please enter credentials!");
            return;
        }

        String sql = "SELECT * FROM User WHERE username = ? AND password = ?";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    navigateToDashboard();
                } else {
                    // Display error in red on the same window
                    lblMessage.setText("Invalid Username or Password!");
                }
            }
        } catch (SQLException | IOException e) {
            e.printStackTrace();
            lblMessage.setText("Database error: Please check connection.");
        }
    }

    private void navigateToDashboard() throws IOException {
        // Ensure path /ui/Dashboard.fxml is correct in your project structure
        Parent root = FXMLLoader.load(getClass().getResource("/ui/Dashboard.fxml"));
        Stage stage = (Stage) txtUsername.getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.setTitle("GearRent Pro - Dashboard");
        stage.centerOnScreen();
    }
}