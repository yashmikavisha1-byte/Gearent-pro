package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import java.io.IOException;
import java.net.URL;

public class DashboardController {

    @FXML private Label lblUserRole;
    @FXML private StackPane contentArea;
    @FXML private Button btnBranches, btnReports, btnInventory, btnCustomers, btnRentals, btnReturns;

    private String currentUserRole;

    @FXML
    public void initialize() {
        // Dashboard can load a default view like 'Statistics.fxml' here if needed
    }

    /**
     * Requirement: Coursework Role-Based Access Control
     */
    public void setUserRole(String role) {
        this.currentUserRole = role;
        if (lblUserRole != null) {
            lblUserRole.setText("Logged in as: " + role);
        }

        // Logic to disable specific features based on role
        if (role != null) {
            String r = role.toUpperCase();
            if (r.equals("STAFF")) {
                if (btnBranches != null) btnBranches.setDisable(true);
                if (btnReports != null) btnReports.setDisable(true);
                if (btnInventory != null) btnInventory.setDisable(true);
            } else if (r.equals("BRANCH_MANAGER")) {
                if (btnBranches != null) btnBranches.setDisable(true);
            }
        }
    }

    @FXML void btnInventoryOnAction(ActionEvent event) { navigateTo("InventoryManagement.fxml"); }
    @FXML void btnCustomersOnAction(ActionEvent event) { navigateTo("CustomerManagement.fxml"); }
    @FXML void btnRentalsOnAction(ActionEvent event) { navigateTo("RentalManagement.fxml"); }
    @FXML void btnReturnsOnAction(ActionEvent event) { navigateTo("ReturnManagement.fxml"); }
    @FXML void btnReportsOnAction(ActionEvent event) { navigateTo("Reports.fxml"); }
    @FXML void btnBranchesOnAction(ActionEvent event) { navigateTo("BranchManagement.fxml"); }
    @FXML void btnOverdueOnAction(ActionEvent event) { navigateTo("OverdueRentals.fxml"); }

    /**
     * FIXED: Enhanced navigation logic with specific folder prioritization
     */
    private void navigateTo(String fxmlFile) {
        try {
            // Priority 1: Check in /ui/ folder (matching your project structure)
            URL resource = getClass().getResource("/ui/" + fxmlFile);

            // Priority 2: Check in /view/ folder (fallback)
            if (resource == null) {
                resource = getClass().getResource("/view/" + fxmlFile);
            }

            if (resource == null) {
                // Last attempt: Check if it's in the root of resources
                resource = getClass().getResource("/" + fxmlFile);
            }

            if (resource == null) {
                new Alert(Alert.AlertType.ERROR, "Could not find FXML file: " + fxmlFile).show();
                return;
            }

            // Load and switch content
            Parent root = FXMLLoader.load(resource);
            if (contentArea != null) {
                contentArea.getChildren().clear();
                contentArea.getChildren().add(root);
            }

        } catch (IOException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error loading screen: " + fxmlFile + "\n" + e.getMessage()).show();
        }
    }

    @FXML
    void btnLogoutOnAction(ActionEvent event) throws IOException {
        if (lblUserRole != null && lblUserRole.getScene() != null) {
            Stage stage = (Stage) lblUserRole.getScene().getWindow();

            // Attempt to find LoginForm
            URL loginResource = getClass().getResource("/ui/LoginForm.fxml");
            if (loginResource == null) {
                loginResource = getClass().getResource("/view/LoginForm.fxml");
            }

            if (loginResource != null) {
                Parent root = FXMLLoader.load(loginResource);
                stage.setScene(new Scene(root));
                stage.setTitle("GearRent Pro - Login");
                stage.centerOnScreen();
            } else {
                new Alert(Alert.AlertType.ERROR, "Login Form not found!").show();
            }
        }
    }
}