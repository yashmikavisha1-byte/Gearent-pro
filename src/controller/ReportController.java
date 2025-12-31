package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import util.DBConnection;

import java.sql.*;

public class ReportController {

    @FXML private Label lblTotalRevenue;
    @FXML private Label lblActiveRentals;
    @FXML private BarChart<String, Double> revenueChart;

    @FXML
    public void initialize() {
        loadSummaryData();
        loadChartData();
    }

    private void loadSummaryData() {
        try (Connection conn = DBConnection.getInstance().getConnection()) {
            // 1. Calculate Total Revenue using the new total_fee column
            String revenueSql = "SELECT SUM(total_fee) FROM Rental";
            PreparedStatement pstRev = conn.prepareStatement(revenueSql);
            ResultSet rsRev = pstRev.executeQuery();
            if (rsRev.next()) {
                lblTotalRevenue.setText(String.format("RS. %.2f", rsRev.getDouble(1)));
            }

            // 2. Count Active Rentals using the status column
            String activeSql = "SELECT COUNT(*) FROM Rental WHERE status = 'ACTIVE'";
            PreparedStatement pstAct = conn.prepareStatement(activeSql);
            ResultSet rsAct = pstAct.executeQuery();
            if (rsAct.next()) {
                lblActiveRentals.setText(String.valueOf(rsAct.getInt(1)));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadChartData() {
        XYChart.Series<String, Double> series = new XYChart.Series<>();
        series.setName("Revenue by Rental ID");

        // Fetch last 5 rentals to show on the chart
        String sql = "SELECT rental_id, total_fee FROM Rental ORDER BY rental_id DESC LIMIT 5";

        try (Connection conn = DBConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                series.getData().add(new XYChart.Data<>("ID: " + rs.getInt("rental_id"), rs.getDouble("total_fee")));
            }
            revenueChart.getData().add(series);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnBackOnAction(ActionEvent event) {
        lblTotalRevenue.getScene().getWindow().hide();
    }
}