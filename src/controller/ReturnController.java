package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import util.DBConnection;
import java.sql.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ReturnController {

    @FXML private TextField txtRentalId;
    @FXML private TextField txtCustomerName;
    @FXML private TextField txtEquipmentName;
    @FXML private TextArea txtNotes;
    @FXML private Label lblLateFee;

    private int currentEquipmentId = -1;
    private double dailyLateFeeRate = 0.0;

    /**
     * Searches for an active rental based on the ID entered.
     * Fetches customer name, equipment name, and late fee rates.
     */
    @FXML
    void btnSearchOnAction(ActionEvent event) {
        String rentalId = txtRentalId.getText();
        if (rentalId.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please enter a Rental ID!").show();
            return;
        }

        String sql = "SELECT r.*, c.name, e.model, e.equipment_id, cat.late_fee " +
                "FROM Rental r " +
                "JOIN Customer c ON r.customer_id = c.customer_id " +
                "JOIN Equipment e ON r.equipment_id = e.equipment_id " +
                "JOIN Category cat ON e.category_id = cat.category_id " +
                "WHERE r.rental_id = ? AND r.status = 'ACTIVE'";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, Integer.parseInt(rentalId));
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                txtCustomerName.setText(rs.getString("name"));
                txtEquipmentName.setText(rs.getString("model"));
                currentEquipmentId = rs.getInt("equipment_id");
                dailyLateFeeRate = rs.getDouble("late_fee");

                // Calculate Late Fee
                LocalDate endDate = rs.getDate("end_date").toLocalDate();
                LocalDate today = LocalDate.now();

                if (today.isAfter(endDate)) {
                    long lateDays = ChronoUnit.DAYS.between(endDate, today);
                    double totalLateFee = lateDays * dailyLateFeeRate;
                    lblLateFee.setText(String.format("Late Fee: RS. %.2f (%d days)", totalLateFee, lateDays));
                } else {
                    lblLateFee.setText("Late Fee: RS. 0.00");
                }
            } else {
                new Alert(Alert.AlertType.ERROR, "No active rental found for this ID!").show();
                clearFields();
            }
        } catch (SQLException | NumberFormatException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Search failed: " + e.getMessage()).show();
        }
    }

    /**
     * Marks the rental as RETURNED and updates equipment status to AVAILABLE.
     */
    @FXML
    void btnReturnOnAction(ActionEvent event) {
        if (currentEquipmentId == -1) {
            new Alert(Alert.AlertType.WARNING, "Please search and select a rental first!").show();
            return;
        }

        Connection conn = null;
        try {
            conn = DBConnection.getInstance().getConnection();
            conn.setAutoCommit(false); // Start Transaction

            // 1. Update Rental Status
            String updateRental = "UPDATE Rental SET status = 'RETURNED' WHERE rental_id = ?";
            PreparedStatement stm1 = conn.prepareStatement(updateRental);
            stm1.setInt(1, Integer.parseInt(txtRentalId.getText()));
            stm1.executeUpdate();

            // 2. Update Equipment Status
            String updateEquip = "UPDATE Equipment SET status = 'AVAILABLE' WHERE equipment_id = ?";
            PreparedStatement stm2 = conn.prepareStatement(updateEquip);
            stm2.setInt(1, currentEquipmentId);
            stm2.executeUpdate();

            conn.commit();
            new Alert(Alert.AlertType.INFORMATION, "Equipment returned successfully!").show();
            clearFields();

        } catch (SQLException e) {
            if (conn != null) try { conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Return failed!").show();
        }
    }

    @FXML
    void btnBackOnAction(ActionEvent event) {
        // Logic to close or navigate back
        txtRentalId.getScene().getWindow().hide();
    }

    private void clearFields() {
        txtCustomerName.clear();
        txtEquipmentName.clear();
        txtNotes.clear();
        lblLateFee.setText("Late Fee: RS. 0.00");
        currentEquipmentId = -1;
    }
}