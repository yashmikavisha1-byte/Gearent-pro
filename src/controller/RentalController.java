package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class RentalController {

    @FXML private DatePicker startDate;
    @FXML private DatePicker endDate;
    @FXML private Label lblTotalFee;
    @FXML private ComboBox<String> cmbCustomer;
    @FXML private ComboBox<String> cmbEquipment;

    private final double DAILY_RATE = 1500.0; // Example rate

    @FXML
    public void initialize() {
        // Prevent NullPointerException by checking if FXML loaded correctly
        if (startDate != null && endDate != null) {
            startDate.valueProperty().addListener((obs, oldVal, newVal) -> calculateFee());
            endDate.valueProperty().addListener((obs, oldVal, newVal) -> calculateFee());
        }
    }

    private void calculateFee() {
        if (startDate.getValue() != null && endDate.getValue() != null) {
            long days = ChronoUnit.DAYS.between(startDate.getValue(), endDate.getValue());
            if (days < 0) {
                lblTotalFee.setText("Invalid Dates");
            } else {
                double total = (days + 1) * DAILY_RATE;
                lblTotalFee.setText(String.format("Total: RS. %.2f", total));
            }
        }
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        if (startDate.getValue() == null || endDate.getValue() == null) {
            new Alert(Alert.AlertType.ERROR, "Please select both dates!").show();
            return;
        }
        System.out.println("Rental Saved from " + startDate.getValue() + " to " + endDate.getValue());
    }

    @FXML
    void btnBackOnAction(ActionEvent event) {
        // Logic to return to Dashboard
    }
}