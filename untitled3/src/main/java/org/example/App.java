package org.example;
import java.util.Locale;
import java.util.Scanner;
public class App {
    private final LoanService loanService = new LoanService();
    public void run() {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);
        LoanAccount activeLoan = null;
        while (true) {
            printMenu(activeLoan);
            int choice = readInt(scanner, "Choose option: ");
            if (activeLoan == null || !activeLoan.isActive()) {
                switch (choice) {
                    case 1 -> activeLoan = applyForLoan(scanner);
                    case 0 -> {
                        System.out.println("Goodbye.");
                        return;
                    }
                    default -> System.out.println("Invalid choice. Try again.");
                }
            } else {
                switch (choice) {
                    case 1 -> printLoanStatus(activeLoan);
                    case 2 -> payEmis(scanner, activeLoan);
                    case 3 -> activeLoan = applyForLoan(scanner);
                    case 0 -> {
                        System.out.println("Goodbye.");
                        return;
                    }
                    default -> System.out.println("Invalid choice. Try again.");
                }
            }
        }
    }
    private void printMenu(LoanAccount state) {
        System.out.println();
        System.out.println("=== HSBC Credit Lab ===");
        if (state == null || !state.isActive()) {
            System.out.println("\n-- No active loan --");
            System.out.println("  1) Apply for a loan");
            System.out.println("  0) Exit");
        } else {
            System.out.println("\n-- Active loan menu --");
            System.out.println("  1) View loan status");
            System.out.println("  2) Pay EMI(s)");
            System.out.println("  3) Apply for a new loan");
            System.out.println("  0) Exit");
        }
    }
    private LoanAccount applyForLoan(Scanner scanner) {
        System.out.println("\nApply for a loan");
        String borrower = readText(scanner, "Borrower name: ");
        int creditScore = readInt(scanner, "Credit score: ");
        double monthlyIncome = readDouble(scanner, "Monthly income: ");
        double principal = readDouble(scanner, "Loan principal: ");
        int tenureMonths = readInt(scanner, "Tenure in months: ");
        LoanProduct product = chooseProduct(scanner);
        try {
            LoanAccount account = loanService.applyForLoan(
                borrower,
                creditScore,
                monthlyIncome,
                principal,
                tenureMonths,
                product
            );
            System.out.println("Application approved.");
            System.out.printf("Approved annual rate: %.2f%%%n", account.getAnnualRatePct());
            System.out.printf("Processing fee: %.2f%n", account.getProcessingFee());
            System.out.printf("Net disbursed: %.2f%n", account.getNetDisbursed());
            System.out.printf("EMI: %.2f%n", account.getEmi());
            return account;
        } catch (IllegalArgumentException ex) {
            System.out.println("Application rejected: " + ex.getMessage());
            return null;
        }
    }
    private LoanProduct chooseProduct(Scanner scanner) {
        while (true) {
            System.out.println("Select loan type:");
            System.out.println("  1) Home (8.5%, fee 0.5%)");
            System.out.println("  2) Car (10.5%, fee 1.0%)");
            System.out.println("  3) Personal (14.0%, fee 2.0%)");
            int choice = readInt(scanner, "Loan type: ");
            try {
                return LoanProduct.fromChoice(choice);
            } catch (IllegalArgumentException ex) {
                System.out.println("Invalid choice. Try again.");
            }
        }
    }
    private void printLoanStatus(LoanAccount state) {
        if (state == null) {
            System.out.println("No active loan.");
            return;
        }
        String status = state.isActive() ? "ACTIVE" : "CLOSED";
        System.out.println("\nLoan status");
        System.out.println("Borrower: " + state.getBorrower());
        System.out.println("Type: " + state.getProduct().displayName());
        System.out.printf("Principal: %.2f%n", state.getPrincipal());
        System.out.printf("Rate (annual): %.2f%%%n", state.getAnnualRatePct());
        System.out.printf("EMI: %.2f%n", state.getEmi());
        System.out.printf("EMIs paid: %d/%d%n", state.getEmisPaid(), state.getTenureMonths());
        System.out.printf("Outstanding: %.2f%n", state.getOutstanding());
        System.out.println("State: " + status);
    }
    private void payEmis(Scanner scanner, LoanAccount state) {
        if (state == null || !state.isActive()) {
            System.out.println("No active loan.");
            return;
        }
        int count = readInt(scanner, "How many EMI payments to make now? ");
        if (count <= 0) {
            System.out.println("Enter a positive number.");
            return;
        }
        for (int i = 0; i < count && state.isActive(); i++) {
            double interest = LoanCalculator.interestComponent(state.getOutstanding(), state.getAnnualRatePct());
            double principalPart = LoanCalculator.principalComponent(state.getEmi(), interest);
            double nextOutstanding = LoanCalculator.outstandingAfterPayment(state.getOutstanding(), principalPart);
            state.recordPayment(nextOutstanding);
            System.out.printf(
                "Payment %d -> Interest: %.2f, Principal: %.2f, Outstanding: %.2f%n",
                i + 1,
                interest,
                principalPart,
                state.getOutstanding()
            );
            if (!state.isActive()) {
                System.out.println("Loan closed.");
            }
        }
    }
    private int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a whole number.");
            }
        }
    }
    private double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a numeric value.");
            }
        }
    }
    private String readText(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Value cannot be empty.");
        }
    }
}
