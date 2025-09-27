package model;

import java.time.LocalDate;

public class Loan {

    private int loanId;            // loan_id
    private int lenderId;          // lender_id
    private int borrowerId;        // borrower_id
    private double principal;      // principal
    private double interestRate;   // interest_rate
    private int tenureMonths;      // tenure_months
    private LocalDate startDate;   // start_date
    private LocalDate dueDate;     // due_date
    private String status;         // active / completed / defaulted
    private String createdAt;      // created_at (as String for simplicity)

    // Default constructor
    public Loan() {}

    // Parameterized constructor
    public Loan(int lenderId, int borrowerId, double principal, double interestRate, int tenureMonths, LocalDate startDate, LocalDate dueDate, String status) {
        this.lenderId = lenderId;
        this.borrowerId = borrowerId;
        this.principal = principal;
        this.interestRate = interestRate;
        this.tenureMonths = tenureMonths;
        this.startDate = startDate;
        this.dueDate = dueDate;
        this.status = status;
    }

    // Getters and Setters
    public int getLoanId() {
        return loanId;
    }
    public void setLoanId(int loanId) {
        this.loanId = loanId;
    }
    public int getLenderId() {
        return lenderId;
    }
    public void setLenderId(int lenderId) {
        this.lenderId = lenderId;
    }
    public int getBorrowerId() {
        return borrowerId;
    }
    public void setBorrowerId(int borrowerId) {
        this.borrowerId = borrowerId;
    }
    public double getPrincipal() {
        return principal;
    }
    public void setPrincipal(double principal) {
        this.principal = principal;
    }
    public double getInterestRate() {
        return interestRate;
    }
    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }
    public int getTenureMonths() {
        return tenureMonths;
    }
    public void setTenureMonths(int tenureMonths) {
        this.tenureMonths = tenureMonths;
    }
    public LocalDate getStartDate() {
        return startDate;
    }
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }
    public LocalDate getDueDate() {
        return dueDate;
    }
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public String getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    // ToString for easy display
    @Override
    public String toString() {
        return "Loan{" +
                "loanId=" + loanId +
                ", lenderId=" + lenderId +
                ", borrowerId=" + borrowerId +
                ", principal=" + principal +
                ", interestRate=" + interestRate +
                ", tenureMonths=" + tenureMonths +
                ", startDate=" + startDate +
                ", dueDate=" + dueDate +
                ", status='" + status + '\'' +
                ", createdAt='" + createdAt + '\'' +
                '}';
    }
}
