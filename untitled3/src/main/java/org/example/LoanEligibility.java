package org.example;

public final class LoanEligibility {
    public static final int MIN_CREDIT_SCORE = 600;

    private LoanEligibility() {
    }

    public static boolean isCreditScoreAcceptable(int score) {
        return score >= MIN_CREDIT_SCORE;
    }

    public static boolean isIncomeSufficient(double principal, double income) {
        return principal <= income * 60.0;
    }

    public static boolean isEligible(int score, double principal, double income) {
        return isCreditScoreAcceptable(score) && isIncomeSufficient(principal, income);
    }

    public static double approvedRate(int score, double baseRate) {
        return score >= 750 ? baseRate : baseRate + 2.0;
    }

    public static String rejectionReason(int score, double principal, double income) {
        if (!isCreditScoreAcceptable(score)) {
            return "Credit score must be at least " + MIN_CREDIT_SCORE + ".";
        }
        if (!isIncomeSufficient(principal, income)) {
            return "Principal exceeds allowed limit (income x 60).";
        }
        return "";
    }
}

