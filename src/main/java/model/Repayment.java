package model;

import java.time.LocalDate;

public class Repayment {

    private int repaymentId;       // repayment_id
    private int loanId;            // loan_id
    private double amountPaid;     // amount_paid
    private LocalDate paymentDate; // payment_date
    private double remainingBalance; // remaining_balance
    private String createdAt;      // created_at (as String for simplicity)

    // Default constructor
    public Repayment() {}

    // Parameterized constructor
    public Repayment(int loanId, double amountPaid, LocalDate paymentDate) {
        this.loanId = loanId;
        this.amountPaid = amountPaid;
        this.paymentDate = paymentDate;
    }

    // Getters and Setters
    public int getRepaymentId() {
        return repaymentId;
    }
    public void setRepaymentId(int repaymentId) {
        this.repaymentId = repaymentId;
    }
    public int getLoanId() {
        return loanId;
    }
    public void setLoanId(int loanId) {
        this.loanId = loanId;
    }
    public double getAmountPaid() {
        return amountPaid;
    }
    public void setAmountPaid(double amountPaid) {
        this.amountPaid = amountPaid;
    }
    public LocalDate getPaymentDate() {
        return paymentDate;
    }
    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }
    public double getRemainingBalance() {
        return remainingBalance;
    }
    public void setRemainingBalance(double remainingBalance) {
        this.remainingBalance = remainingBalance;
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
        return "Repayment{" +
                "repaymentId=" + repaymentId +
                ", loanId=" + loanId +
                ", amountPaid=" + amountPaid +
                ", paymentDate=" + paymentDate +
                ", remainingBalance=" + remainingBalance +
                ", createdAt='" + createdAt + '\'' +
                '}';
    }
}
