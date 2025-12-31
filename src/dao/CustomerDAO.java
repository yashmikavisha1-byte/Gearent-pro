package dao;

import entity.Customer;
import entity.MembershipType;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {

    /**
     * Helper to find the correct column names for 'contact' and 'membership'
     * to avoid "Column not found" errors across different DB environments.
     */
    private String[] getDynamicColumns() {
        String[] cols = {"contact_no", "membership_level"}; // Defaults
        String sql = "SELECT * FROM Customer LIMIT 1";

        try (Connection conn = DBConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            ResultSetMetaData metaData = rs.getMetaData();
            for (int i = 1; i <= metaData.getColumnCount(); i++) {
                String name = metaData.getColumnName(i).toLowerCase();
                if (name.equals("contact")) cols[0] = "contact";
                if (name.equals("membership_type")) cols[1] = "membership_type";
            }
        } catch (SQLException e) {
            // If table is empty or doesn't exist, defaults remain
        }
        return cols;
    }

    public List<Customer> getAllCustomers() {
        List<Customer> customers = new ArrayList<>();
        String[] cols = getDynamicColumns();
        String sql = "SELECT * FROM Customer";

        try (Connection conn = DBConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String levelStr = rs.getString(cols[1]);
                MembershipType membershipType = MembershipType.REGULAR;
                if (levelStr != null) {
                    try {
                        membershipType = MembershipType.valueOf(levelStr.toUpperCase());
                    } catch (Exception e) { /* fallback */ }
                }

                customers.add(new Customer(
                        rs.getInt("customer_id"),
                        rs.getString("name"),
                        rs.getString("nic_passport"),
                        rs.getString(cols[0]),
                        rs.getString("email"),
                        rs.getString("address"),
                        membershipType
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching customers: " + e.getMessage());
        }
        return customers;
    }

    public boolean addCustomer(Customer customer) {
        String[] cols = getDynamicColumns();
        String sql = "INSERT INTO Customer (name, nic_passport, " + cols[0] + ", email, address, " + cols[1] + ") VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, customer.getName());
            pstmt.setString(2, customer.getNicPassport());
            pstmt.setString(3, customer.getContact());
            pstmt.setString(4, customer.getEmail());
            pstmt.setString(5, customer.getAddress());
            pstmt.setString(6, customer.getMembershipType() != null ? customer.getMembershipType().name() : "REGULAR");

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error adding customer: " + e.getMessage());
        }
    }

    public void updateCustomer(Customer customer) {
        String[] cols = getDynamicColumns();
        String sql = "UPDATE Customer SET name=?, nic_passport=?, " + cols[0] + "=?, email=?, address=?, " + cols[1] + "=? WHERE customer_id=?";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, customer.getName());
            pstmt.setString(2, customer.getNicPassport());
            pstmt.setString(3, customer.getContact());
            pstmt.setString(4, customer.getEmail());
            pstmt.setString(5, customer.getAddress());
            pstmt.setString(6, customer.getMembershipType().name());
            pstmt.setInt(7, customer.getCustomerId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error updating customer: " + e.getMessage());
        }
    }

    public void deleteCustomer(int customerId) {
        String sql = "DELETE FROM Customer WHERE customer_id=?";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, customerId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting customer: " + e.getMessage());
        }
    }
}