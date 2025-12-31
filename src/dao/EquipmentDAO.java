package dao;

import entity.*;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EquipmentDAO {

    public boolean addEquipment(Equipment equipment) {
        String sql = "INSERT INTO Equipment (category_id, branch_id, brand, model, purchase_year, base_price, security_deposit, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, equipment.getCategory().getCategoryId());
            ps.setInt(2, equipment.getBranch().getBranchId());
            ps.setString(3, equipment.getBrand());
            ps.setString(4, equipment.getModel());
            ps.setInt(5, equipment.getPurchaseYear());
            ps.setDouble(6, equipment.getBasePrice());
            ps.setDouble(7, equipment.getSecurityDeposit());
            ps.setString(8, equipment.getStatus().name());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error adding equipment: " + e.getMessage());
        }
    }

    public void updateEquipment(Equipment equipment) {
        String sql = "UPDATE Equipment SET category_id=?, branch_id=?, brand=?, model=?, purchase_year=?, base_price=?, security_deposit=?, status=? WHERE equipment_id=?";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, equipment.getCategory().getCategoryId());
            ps.setInt(2, equipment.getBranch().getBranchId());
            ps.setString(3, equipment.getBrand());
            ps.setString(4, equipment.getModel());
            ps.setInt(5, equipment.getPurchaseYear());
            ps.setDouble(6, equipment.getBasePrice());
            ps.setDouble(7, equipment.getSecurityDeposit());
            ps.setString(8, equipment.getStatus().name());
            ps.setInt(9, equipment.getEquipmentId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error updating equipment: " + e.getMessage());
        }
    }

    public void deleteEquipment(int equipmentId) {
        String sql = "DELETE FROM Equipment WHERE equipment_id=?";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, equipmentId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting equipment: " + e.getMessage());
        }
    }

    public List<Equipment> getAllEquipment() {
        List<Equipment> list = new ArrayList<>();
        String sql = "SELECT e.*, c.name AS cat_name, c.base_price_factor, b.name AS branch_name " +
                "FROM Equipment e " +
                "INNER JOIN Category c ON e.category_id = c.category_id " +
                "INNER JOIN Branch b ON e.branch_id = b.branch_id";
        try (Connection conn = DBConnection.getInstance().getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapResultSetToEquipment(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error loading equipment inventory: " + e.getMessage());
        }
        return list;
    }

    public Equipment getEquipmentById(int id) {
        String sql = "SELECT e.*, c.name AS cat_name, c.base_price_factor, b.name AS branch_name " +
                "FROM Equipment e " +
                "INNER JOIN Category c ON e.category_id = c.category_id " +
                "INNER JOIN Branch b ON e.branch_id = b.branch_id " +
                "WHERE e.equipment_id = ?";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToEquipment(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching equipment by ID: " + e.getMessage());
        }
        return null;
    }

    private Equipment mapResultSetToEquipment(ResultSet rs) throws SQLException {
        Category category = new Category();
        category.setCategoryId(rs.getInt("category_id"));
        category.setName(rs.getString("cat_name"));
        category.setBasePriceFactor(rs.getDouble("base_price_factor"));

        Branch branch = new Branch();
        branch.setBranchId(rs.getInt("branch_id"));
        branch.setName(rs.getString("branch_name"));

        Equipment eq = new Equipment();
        eq.setEquipmentId(rs.getInt("equipment_id"));
        eq.setBrand(rs.getString("brand"));
        eq.setModel(rs.getString("model"));
        eq.setPurchaseYear(rs.getInt("purchase_year"));
        eq.setBasePrice(rs.getDouble("base_price"));
        eq.setSecurityDeposit(rs.getDouble("security_deposit"));

        String statusStr = rs.getString("status");
        if (statusStr != null) {
            eq.setStatus(EquipmentStatus.valueOf(statusStr.toUpperCase()));
        }

        eq.setCategory(category);
        eq.setBranch(branch);
        return eq;
    }
}