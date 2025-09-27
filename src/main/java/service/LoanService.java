package service;

import dao.LoanDAO;
import model.Loan;

import java.time.LocalDate;

public class LoanService {

    private LoanDAO loanDAO;

    public LoanService() {
        this.loanDAO = new LoanDAO();
    }

    // ✅ Create a new loan
    public void createLoan(int lenderId, int borrowerId, double principal, double interestRate, int tenureMonths) {
        LocalDate startDate = LocalDate.now();
        LocalDate dueDate = startDate.plusMonths(tenureMonths);

        Loan loan = new Loan(lenderId, borrowerId, principal, interestRate, tenureMonths, startDate, dueDate, "active");
        loanDAO.addLoan(loan);
        System.out.println("Loan created successfully for borrower ID: " + borrowerId);
    }

    // ✅ Get loan by ID
    public Loan getLoanById(int loanId) {
        return loanDAO.getLoanById(loanId);
    }

    // ✅ Update loan status manually (usually updated via repayment triggers)
    public void updateLoanStatus(int loanId, String status) {
        loanDAO.updateLoanStatus(loanId, status);
    }

    // ✅ Calculate EMI (Equated Monthly Installment)
    public double calculateEMI(double principal, double annualInterestRate, int tenureMonths) {
        double monthlyRate = annualInterestRate / 12 / 100;
        double emi = (principal * monthlyRate * Math.pow(1 + monthlyRate, tenureMonths))
                / (Math.pow(1 + monthlyRate, tenureMonths) - 1);
        return emi;
    }
}
