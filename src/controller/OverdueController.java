package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class OverdueController {

    @FXML private TableView<OverdueTM> tblOverdue;
    @FXML private TableColumn<OverdueTM, Integer> colRentalId;
    @FXML private TableColumn<OverdueTM, String> colCustomer;
    @FXML private TableColumn<OverdueTM, String> colEquipment;
    @FXML private TableColumn<OverdueTM, String> colDueDate;
    @FXML private TableColumn<OverdueTM, Long> colDaysOverdue;
    @FXML private TableColumn<OverdueTM, Double> colLateFee;

    public void initialize() {
        // Map columns to the OverdueTM fields
        colRentalId.setCellValueFactory(new PropertyValueFactory<>("rentalId"));
        colCustomer.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        colEquipment.setCellValueFactory(new PropertyValueFactory<>("equipmentName"));
        colDueDate.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        colDaysOverdue.setCellValueFactory(new PropertyValueFactory<>("daysOverdue"));
        colLateFee.setCellValueFactory(new PropertyValueFactory<>("lateFee"));

        loadOverdueItems();
    }

    private void loadOverdueItems() {
        ObservableList<OverdueTM> list = FXCollections.observableArrayList();

        // Correct SQL Query using CURDATE() and status column
        String sql = "SELECT r.rental_id, c.name, e.model, r.end_date, cat.late_fee " +
                "FROM Rental r " +
                "JOIN Customer c ON r.customer_id = c.customer_id " +
                "JOIN Equipment e ON r.equipment_id = e.equipment_id " +
                "JOIN Category cat ON e.category_id = cat.category_id " +
                "WHERE r.end_date < CURDATE() AND r.status = 'ACTIVE'";

        try (Connection conn = DBConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                LocalDate dueDate = rs.getDate("end_date").toLocalDate();
                long daysOver = ChronoUnit.DAYS.between(dueDate, LocalDate.now());
                double dailyLateFee = rs.getDouble("late_fee");
                double totalPenalty = daysOver * dailyLateFee;

                list.add(new OverdueTM(
                        rs.getInt("rental_id"),
                        rs.getString("name"),
                        rs.getString("model"),
                        dueDate.toString(),
                        daysOver,
                        totalPenalty
                ));
            }
            tblOverdue.setItems(list);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnRefreshOnAction(ActionEvent event) {
        loadOverdueItems();
    }

    @FXML
    void btnCloseOnAction(ActionEvent event) {
        tblOverdue.getScene().getWindow().hide();
    }

    // Table Model Class
    public static class OverdueTM {
        private int rentalId;
        private String customerName;
        private String equipmentName;
        private String dueDate;
        private long daysOverdue;
        private double lateFee;

        public OverdueTM(int rentalId, String customerName, String equipmentName, String dueDate, long daysOverdue, double lateFee) {
            this.rentalId = rentalId;
            this.customerName = customerName;
            this.equipmentName = equipmentName;
            this.dueDate = dueDate;
            this.daysOverdue = daysOverdue;
            this.lateFee = lateFee;
        }

        public int getRentalId() { return rentalId; }
        public String getCustomerName() { return customerName; }
        public String getEquipmentName() { return equipmentName; }
        public String getDueDate() { return dueDate; }
        public long getDaysOverdue() { return daysOverdue; }
        public double getLateFee() { return lateFee; }
    }
}