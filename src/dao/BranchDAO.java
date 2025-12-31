package dao;

import entity.Branch;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class BranchDAO {

    public List<Branch> getAllBranches() {
        List<Branch> branches = new ArrayList<>();
        String sql = "SELECT * FROM Branch";

        // FIXED: Changed to DBConnection.getInstance().getConnection()
        try (Connection conn = DBConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Branch branch = new Branch();
                branch.setBranchId(rs.getInt("branch_id"));
                branch.setName(rs.getString("name"));
                branch.setAddress(rs.getString("address"));
                branch.setContact(rs.getString("contact"));
                branch.setBranchCode(rs.getString("branch_code"));
                branches.add(branch);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return branches;
    }

    public void addBranch(Branch branch) {
        String sql = "INSERT INTO Branch (name, address, contact, branch_code) VALUES (?, ?, ?, ?)";

        // FIXED: Changed to DBConnection.getInstance().getConnection()
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, branch.getName());
            pstmt.setString(2, branch.getAddress());
            pstmt.setString(3, branch.getContact());
            pstmt.setString(4, branch.getBranchCode());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateBranch(Branch branch) {
        String sql = "UPDATE Branch SET name=?, address=?, contact=?, branch_code=? WHERE branch_id=?";

        // FIXED: Changed to DBConnection.getInstance().getConnection()
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, branch.getName());
            pstmt.setString(2, branch.getAddress());
            pstmt.setString(3, branch.getContact());
            pstmt.setString(4, branch.getBranchCode());
            pstmt.setInt(5, branch.getBranchId());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteBranch(int branchId) {
        String sql = "DELETE FROM Branch WHERE branch_id=?";

        // FIXED: Changed to DBConnection.getInstance().getConnection()
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, branchId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Branch getBranchById(int id) {
        String sql = "SELECT * FROM Branch WHERE branch_id = ?";
        // FIXED: Changed to DBConnection.getInstance().getConnection()
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Branch branch = new Branch();
                    branch.setBranchId(rs.getInt("branch_id"));
                    branch.setName(rs.getString("name"));
                    branch.setAddress(rs.getString("address"));
                    branch.setContact(rs.getString("contact"));
                    branch.setBranchCode(rs.getString("branch_code"));
                    return branch;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}