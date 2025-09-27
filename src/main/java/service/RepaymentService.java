package service;

import dao.LoanDAO;
import dao.RepaymentDAO;
import model.Loan;
import model.Repayment;

import java.time.LocalDate;
import java.util.List;

public class RepaymentService {

    private RepaymentDAO repaymentDAO;
    private LoanDAO loanDAO;

    public RepaymentService() {
        this.repaymentDAO = new RepaymentDAO();
        this.loanDAO = new LoanDAO();
    }

    // ✅ Make a repayment
    public void makeRepayment(int loanId, double amount) {
        Loan loan = loanDAO.getLoanById(loanId);
        if (loan == null) {
            System.out.println("Loan not found with ID: " + loanId);
            return;
        }

        // Fetch latest remaining balance
        List<Repayment> repayments = repaymentDAO.getRepaymentsByLoanId(loanId);
        double totalPaid = repayments.stream().mapToDouble(Repayment::getAmountPaid).sum();
        double remaining = loan.getPrincipal() - totalPaid;

        if (amount > remaining) {
            System.out.println("Repayment amount exceeds remaining balance. Remaining: " + remaining);
            return;
        }

        // Create repayment object
        Repayment repayment = new Repayment(loanId, amount, LocalDate.now());
        repayment.setRemainingBalance(remaining - amount); // Trigger in DB may also handle this
        repaymentDAO.makeRepayment(repayment);

        // Update loan status if fully paid
        if (repayment.getRemainingBalance() <= 0) {
            loanDAO.updateLoanStatus(loanId, "completed");
            System.out.println("Loan fully repaid! Status updated to completed.");
        }
    }

    // ✅ Get all repayments for a loan
    public void printRepaymentsForLoan(int loanId) {
        List<Repayment> repayments = repaymentDAO.getRepaymentsByLoanId(loanId);
        if (repayments.isEmpty()) {
            System.out.println("No repayments found for Loan ID: " + loanId);
            return;
        }

        System.out.println("Repayments for Loan ID: " + loanId);
        for (Repayment r : repayments) {
            System.out.println(r);
        }
    }
}
