package org.example;
public class LoanService {
    public LoanAccount applyForLoan(
        String borrower,
        int creditScore,
        double monthlyIncome,
        double principal,
        int tenureMonths,
        LoanProduct product
    ) {
        if (borrower == null || borrower.trim().isEmpty()) {
            throw new IllegalArgumentException("Borrower name cannot be empty.");
        }
        if (monthlyIncome <= 0) {
            throw new IllegalArgumentException("Income must be positive.");
        }
        if (principal <= 0) {
            throw new IllegalArgumentException("Principal must be positive.");
        }
        if (tenureMonths <= 0) {
            throw new IllegalArgumentException("Tenure must be positive.");
        }
        if (product == null) {
            throw new IllegalArgumentException("Loan product is required.");
        }
        String rejectionReason = LoanEligibility.rejectionReason(creditScore, principal, monthlyIncome);
        if (!rejectionReason.isEmpty()) {
            throw new IllegalArgumentException(rejectionReason);
        }
        double approvedRate = LoanEligibility.approvedRate(creditScore, product.baseRate());
        double emi = LoanCalculator.calculateEmi(principal, approvedRate, tenureMonths);
        double fee = LoanCalculator.processingFee(principal, product.feePercent());
        double netDisbursed = LoanCalculator.netDisbursed(principal, fee);
        return new LoanAccount(
            borrower.trim(),
            product,
            creditScore,
            monthlyIncome,
            principal,
            tenureMonths,
            approvedRate,
            emi,
            fee,
            netDisbursed
        );
    }
    public void payEmis(LoanAccount account, int count) {
        if (account == null) {
            throw new IllegalArgumentException("Loan account is required.");
        }
        if (count <= 0) {
            throw new IllegalArgumentException("Payment count must be positive.");
        }
        if (!account.isActive()) {
            return;
        }
        for (int i = 0; i < count && account.isActive(); i++) {
            double interest = LoanCalculator.interestComponent(account.getOutstanding(), account.getAnnualRatePct());
            double principalPart = LoanCalculator.principalComponent(account.getEmi(), interest);
            double nextOutstanding = LoanCalculator.outstandingAfterPayment(account.getOutstanding(), principalPart);
            account.recordPayment(nextOutstanding);
        }
    }
}
