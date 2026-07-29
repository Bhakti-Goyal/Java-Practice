package org.example;

public final class LoanCalculator {
    private LoanCalculator() {
    }

    public static double calculateEmi(double principal, double annualRatePct, int months) {
        if (principal <= 0 || annualRatePct < 0 || months <= 0) {
            throw new IllegalArgumentException("Invalid input for EMI calculation.");
        }

        if (annualRatePct == 0) {
            return principal / months;
        }

        double monthlyRate = annualRatePct / 1200.0;
        double pow = Math.pow(1 + monthlyRate, months);
        return principal * monthlyRate * pow / (pow - 1);
    }

    public static double processingFee(double principal, double feePercent) {
        if (principal < 0 || feePercent < 0) {
            throw new IllegalArgumentException("Principal and fee percent must be non-negative.");
        }
        return principal * feePercent / 100.0;
    }

    public static double netDisbursed(double principal, double processingFee) {
        if (principal < 0 || processingFee < 0) {
            throw new IllegalArgumentException("Principal and processing fee must be non-negative.");
        }
        return principal - processingFee;
    }

    public static double interestComponent(double outstanding, double annualRatePct) {
        if (outstanding < 0 || annualRatePct < 0) {
            throw new IllegalArgumentException("Outstanding and rate must be non-negative.");
        }
        return outstanding * annualRatePct / 1200.0;
    }

    public static double principalComponent(double emi, double interestComponent) {
        if (emi < 0 || interestComponent < 0) {
            throw new IllegalArgumentException("EMI and interest must be non-negative.");
        }
        return Math.max(0.0, emi - interestComponent);
    }

    public static double outstandingAfterPayment(double outstanding, double principalComponent) {
        if (outstanding < 0 || principalComponent < 0) {
            throw new IllegalArgumentException("Outstanding and principal component must be non-negative.");
        }
        return Math.max(0.0, outstanding - principalComponent);
    }
}

