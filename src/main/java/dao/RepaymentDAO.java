package dao;

import model.Repayment;
import util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RepaymentDAO {

    // ✅ Add a new repayment
    public void makeRepayment(Repayment repayment) {
        String sql = "INSERT INTO repayments(loan_id, amount_paid, payment_date, remaining_balance) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, repayment.getLoanId());
            stmt.setDouble(2, repayment.getAmountPaid());
            stmt.setDate(3, Date.valueOf(repayment.getPaymentDate()));
            stmt.setDouble(4, repayment.getRemainingBalance()); // Can be calculated using trigger in DB

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    repayment.setRepaymentId(rs.getInt(1));
                }
                System.out.println("Repayment added successfully with ID: " + repayment.getRepaymentId());
            }

        } catch (SQLException e) {
            System.err.println("Error adding repayment: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ✅ Get all repayments by loan ID
    public List<Repayment> getRepaymentsByLoanId(int loanId) {
        List<Repayment> repayments = new ArrayList<>();
        String sql = "SELECT * FROM repayments WHERE loan_id=? ORDER BY payment_date ASC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, loanId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Repayment r = new Repayment();
                r.setRepaymentId(rs.getInt("repayment_id"));
                r.setLoanId(rs.getInt("loan_id"));
                r.setAmountPaid(rs.getDouble("amount_paid"));
                r.setPaymentDate(rs.getDate("payment_date").toLocalDate());
                r.setRemainingBalance(rs.getDouble("remaining_balance"));
                r.setCreatedAt(rs.getString("created_at"));
                repayments.add(r);
            }

        } catch (SQLException e) {
            System.err.println("Error fetching repayments: " + e.getMessage());
            e.printStackTrace();
        }

        return repayments;
    }

    // ✅ Update repayment (rarely used, but included)
    public void updateRepayment(Repayment repayment) {
        String sql = "UPDATE repayments SET amount_paid=?, payment_date=?, remaining_balance=? WHERE repayment_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, repayment.getAmountPaid());
            stmt.setDate(2, Date.valueOf(repayment.getPaymentDate()));
            stmt.setDouble(3, repayment.getRemainingBalance());
            stmt.setInt(4, repayment.getRepaymentId());

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Repayment updated successfully!");
            }

        } catch (SQLException e) {
            System.err.println("Error updating repayment: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ✅ Delete repayment
    public void deleteRepayment(int repaymentId) {
        String sql = "DELETE FROM repayments WHERE repayment_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, repaymentId);
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Repayment deleted successfully!");
            }

        } catch (SQLException e) {
            System.err.println("Error deleting repayment: " + e.getMessage());
            e.printStackTrace();
        }
    }


}
