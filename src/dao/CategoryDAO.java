package dao;

import entity.Category;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CategoryDAO {

    public List<Category> getAllCategories() {
        List<Category> categories = new ArrayList<>();
        String sql = "SELECT * FROM Category";

        // FIXED: Using getInstance().getConnection()
        try (Connection conn = DBConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Category category = new Category(
                        rs.getInt("category_id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getDouble("base_price_factor"),
                        rs.getDouble("weekend_multiplier"),
                        rs.getDouble("late_fee")
                );
                categories.add(category);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return categories;
    }

    public void addCategory(Category category) {
        String sql = "INSERT INTO Category " +
                "(name, description, base_price_factor, weekend_multiplier, late_fee) " +
                "VALUES (?, ?, ?, ?, ?)";

        // FIXED: Using getInstance().getConnection()
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, category.getName());
            pstmt.setString(2, category.getDescription());
            pstmt.setDouble(3, category.getBasePriceFactor());
            pstmt.setDouble(4, category.getWeekendMultiplier());
            pstmt.setDouble(5, category.getLateFee());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateCategory(Category category) {
        String sql = "UPDATE Category SET " +
                "name=?, description=?, base_price_factor=?, weekend_multiplier=?, late_fee=? " +
                "WHERE category_id=?";

        // FIXED: Using getInstance().getConnection()
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, category.getName());
            pstmt.setString(2, category.getDescription());
            pstmt.setDouble(3, category.getBasePriceFactor());
            pstmt.setDouble(4, category.getWeekendMultiplier());
            pstmt.setDouble(5, category.getLateFee());
            pstmt.setInt(6, category.getCategoryId());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteCategory(int categoryId) {
        String sql = "DELETE FROM Category WHERE category_id=?";

        // FIXED: Using getInstance().getConnection()
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, categoryId);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Category getCategoryById(int id) {
        String sql = "SELECT * FROM Category WHERE category_id = ?";
        // FIXED: Using getInstance().getConnection()
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Category(
                            rs.getInt("category_id"),
                            rs.getString("name"),
                            rs.getString("description"),
                            rs.getDouble("base_price_factor"),
                            rs.getDouble("weekend_multiplier"),
                            rs.getDouble("late_fee")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}