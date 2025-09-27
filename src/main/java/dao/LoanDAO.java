package dao;

import model.Loan;
import util.DBConnection;

import java.sql.*;
import java.time.LocalDate;

public class LoanDAO {

    // ✅ Add new loan
    public void addLoan(Loan loan) {
        String sql = "INSERT INTO loans(lender_id, borrower_id, principal, interest_rate, tenure_months, start_date, due_date, status) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, loan.getLenderId());
            stmt.setInt(2, loan.getBorrowerId());
            stmt.setDouble(3, loan.getPrincipal());
            stmt.setDouble(4, loan.getInterestRate());
            stmt.setInt(5, loan.getTenureMonths());
            stmt.setDate(6, Date.valueOf(loan.getStartDate()));
            stmt.setDate(7, Date.valueOf(loan.getDueDate()));
            stmt.setString(8, loan.getStatus());

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    loan.setLoanId(rs.getInt(1));
                }
                System.out.println("Loan added successfully with ID: " + loan.getLoanId());
            }

        } catch (SQLException e) {
            System.err.println("Error adding loan: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ✅ Get loan by ID
    public Loan getLoanById(int loanId) {
        String sql = "SELECT * FROM loans WHERE loan_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, loanId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Loan loan = new Loan();
                loan.setLoanId(rs.getInt("loan_id"));
                loan.setLenderId(rs.getInt("lender_id"));
                loan.setBorrowerId(rs.getInt("borrower_id"));
                loan.setPrincipal(rs.getDouble("principal"));
                loan.setInterestRate(rs.getDouble("interest_rate"));
                loan.setTenureMonths(rs.getInt("tenure_months"));
                loan.setStartDate(rs.getDate("start_date").toLocalDate());
                loan.setDueDate(rs.getDate("due_date").toLocalDate());
                loan.setStatus(rs.getString("status"));
                loan.setCreatedAt(rs.getString("created_at"));
                return loan;
            }

        } catch (SQLException e) {
            System.err.println("Error fetching loan: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    // ✅ Update loan status
    public void updateLoanStatus(int loanId, String status) {
        String sql = "UPDATE loans SET status=? WHERE loan_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, status);
            stmt.setInt(2, loanId);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Loan status updated successfully!");
            }

        } catch (SQLException e) {
            System.err.println("Error updating loan status: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ✅ Delete loan
    public void deleteLoan(int loanId) {
        String sql = "DELETE FROM loans WHERE loan_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, loanId);
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Loan deleted successfully!");
            }

        } catch (SQLException e) {
            System.err.println("Error deleting loan: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
