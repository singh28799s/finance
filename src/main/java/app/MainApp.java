package app;

import service.LoanService;
import service.RepaymentService;
import service.UserService;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UserService userService = new UserService();
        LoanService loanService = new LoanService();
        RepaymentService repaymentService = new RepaymentService();

        while (true) {
            System.out.println("\n=== Cooperative Bank System ===");
            System.out.println("1. Register User");
            System.out.println("2. Create Loan");
            System.out.println("3. Make Repayment");
            System.out.println("4. Calculate EMI");
            System.out.println("5. View All Users");
            System.out.println("6. View All Loans");
            System.out.println("7. Print Receipt");
            System.out.println("8. Exit");
            System.out.print("Choose option: ");

            int choice = -1;
            try {
                choice = sc.nextInt();
                sc.nextLine(); // consume newline
            } catch (InputMismatchException e) {
                System.out.println("❌ Invalid input! Please enter a number.");
                sc.nextLine(); // clear buffer
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Enter password: ");
                    String password = sc.nextLine();
                    System.out.print("Enter role (lender/borrower): ");
                    String role = sc.nextLine();
                    userService.registerUser(name, email, phone, password, role);
                    break;

                case 2:
                    System.out.print("Enter lender ID: ");
                    int lenderId = sc.nextInt();
                    System.out.print("Enter borrower ID: ");
                    int borrowerId = sc.nextInt();
                    System.out.print("Enter principal amount: ");
                    double principal = sc.nextDouble();
                    System.out.print("Enter annual interest rate (%): ");
                    double rate = sc.nextDouble();
                    System.out.print("Enter tenure in months: ");
                    int tenure = sc.nextInt();
                    loanService.createLoan(lenderId, borrowerId, principal, rate, tenure);
                    break;

                case 3:
                    System.out.print("Enter Loan ID: ");
                    int loanId = sc.nextInt();
                    System.out.print("Enter repayment amount: ");
                    double amount = sc.nextDouble();
                    repaymentService.makeRepayment(loanId, amount);
                    repaymentService.printRepaymentsForLoan(loanId);
                    break;

                case 4:
                    System.out.print("Enter principal amount: ");
                    double p = sc.nextDouble();
                    System.out.print("Enter annual interest rate (%): ");
                    double r = sc.nextDouble();
                    System.out.print("Enter tenure in months: ");
                    int t = sc.nextInt();
                    double emi = loanService.calculateEMI(p, r, t);
                    System.out.println("Monthly EMI: " + String.format("%.2f", emi));
                    break;


                default:
                    System.out.println("Invalid option! Try again.");
            }
        }
    }
}
