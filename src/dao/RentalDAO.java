package dao;

import util.DBConnection;
import entity.Rental;
import entity.Customer;
import entity.Equipment;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RentalDAO {

    /**
     * Saves a rental and updates equipment status in a single transaction.
     */
    public boolean saveRentalWithTransaction(Rental rental) {
        Connection connection = null;
        try {
            connection = DBConnection.getInstance().getConnection();
            connection.setAutoCommit(false); // Start Transaction

            // 1. Insert Rental Record
            String sqlRental = "INSERT INTO Rental (customer_id, equipment_id, start_date, end_date, total_fee, status) VALUES (?,?,?,?,?,?)";
            try (PreparedStatement stm1 = connection.prepareStatement(sqlRental)) {
                stm1.setInt(1, rental.getCustomer().getCustomerId());
                stm1.setInt(2, rental.getEquipment().getEquipmentId());
                stm1.setDate(3, Date.valueOf(rental.getStartDate()));
                stm1.setDate(4, Date.valueOf(rental.getEndDate()));
                stm1.setDouble(5, rental.getTotalFee());
                stm1.setString(6, "ACTIVE");
                stm1.executeUpdate();
            }

            // 2. Update Equipment Status
            String sqlUpdateEquip = "UPDATE Equipment SET status = 'RENTED' WHERE equipment_id = ?";
            try (PreparedStatement stm2 = connection.prepareStatement(sqlUpdateEquip)) {
                stm2.setInt(1, rental.getEquipment().getEquipmentId());
                stm2.executeUpdate();
            }

            connection.commit(); // Commit Transaction
            return true;
        } catch (SQLException e) {
            if (connection != null) {
                try { connection.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            }
            e.printStackTrace();
            return false;
        } finally {
            if (connection != null) {
                try { connection.setAutoCommit(true); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }

    /**
     * Calculates the total security deposit for active rentals of a customer.
     */
    public double getCustomerActiveDepositTotal(int customerId) {
        String sql = "SELECT SUM(e.security_deposit) FROM Rental r " +
                "JOIN Equipment e ON r.equipment_id = e.equipment_id " +
                "WHERE r.customer_id = ? AND r.status = 'ACTIVE'";
        try (Connection connection = DBConnection.getInstance().getConnection();
             PreparedStatement stm = connection.prepareStatement(sql)) {

            stm.setInt(1, customerId);
            try (ResultSet rst = stm.executeQuery()) {
                if (rst.next()) return rst.getDouble(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0.0;
    }

    /**
     * Fully implemented getAll() to fetch history and prevent build errors.
     */
    public List<Rental> getAll() {
        List<Rental> rentalList = new ArrayList<>();
        String sql = "SELECT r.*, c.name as customer_name, e.brand, e.model " +
                "FROM Rental r " +
                "JOIN Customer c ON r.customer_id = c.customer_id " +
                "JOIN Equipment e ON r.equipment_id = e.equipment_id";

        try (Connection connection = DBConnection.getInstance().getConnection();
             Statement stm = connection.createStatement();
             ResultSet rst = stm.executeQuery(sql)) {

            while (rst.next()) {
                Rental rental = new Rental();
                rental.setRentalId(rst.getInt("rental_id"));
                rental.setStartDate(rst.getDate("start_date").toLocalDate());
                rental.setEndDate(rst.getDate("end_date").toLocalDate());
                rental.setTotalFee(rst.getDouble("total_fee"));
                rental.setStatus(rst.getString("status"));

                // Shallow entities for display in TableView
                Customer customer = new Customer();
                customer.setName(rst.getString("customer_name"));
                rental.setCustomer(customer);

                Equipment equipment = new Equipment();
                equipment.setBrand(rst.getString("brand"));
                equipment.setModel(rst.getString("model"));
                rental.setEquipment(equipment);

                rentalList.add(rental);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rentalList;
    }
}