package org.example;

public class LoanAccount {
    private final String borrower;
    private final LoanProduct product;
    private final int creditScore;
    private final double monthlyIncome;
    private final double principal;
    private final int tenureMonths;
    private final double annualRatePct;
    private final double emi;
    private final double processingFee;
    private final double netDisbursed;
    private double outstanding;
    private int emisPaid;
    private boolean active;

    public LoanAccount(
        String borrower,
        LoanProduct product,
        int creditScore,
        double monthlyIncome,
        double principal,
        int tenureMonths,
        double annualRatePct,
        double emi,
        double processingFee,
        double netDisbursed
    ) {
        this.borrower = borrower;
        this.product = product;
        this.creditScore = creditScore;
        this.monthlyIncome = monthlyIncome;
        this.principal = principal;
        this.tenureMonths = tenureMonths;
        this.annualRatePct = annualRatePct;
        this.emi = emi;
        this.processingFee = processingFee;
        this.netDisbursed = netDisbursed;
        this.outstanding = principal;
        this.emisPaid = 0;
        this.active = true;
    }

    public String getBorrower() {
        return borrower;
    }

    public LoanProduct getProduct() {
        return product;
    }

    public int getCreditScore() {
        return creditScore;
    }

    public double getMonthlyIncome() {
        return monthlyIncome;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getTenureMonths() {
        return tenureMonths;
    }

    public double getAnnualRatePct() {
        return annualRatePct;
    }

    public double getEmi() {
        return emi;
    }

    public double getProcessingFee() {
        return processingFee;
    }

    public double getNetDisbursed() {
        return netDisbursed;
    }

    public double getOutstanding() {
        return outstanding;
    }

    public int getEmisPaid() {
        return emisPaid;
    }

    public boolean isActive() {
        return active;
    }

    void recordPayment(double nextOutstanding) {
        this.outstanding = nextOutstanding;
        this.emisPaid++;
        if (this.outstanding <= 0.0 || this.emisPaid >= this.tenureMonths) {
            close();
        }
    }

    void close() {
        this.outstanding = 0.0;
        this.active = false;
    }
}

