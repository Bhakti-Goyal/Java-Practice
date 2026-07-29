package org.example;

public enum LoanProduct {
    HOME("Home", 8.5, 0.5),
    CAR("Car", 10.5, 1.0),
    PERSONAL("Personal", 14.0, 2.0);

    private final String displayName;
    private final double baseRate;
    private final double feePercent;

    LoanProduct(String displayName, double baseRate, double feePercent) {
        this.displayName = displayName;
        this.baseRate = baseRate;
        this.feePercent = feePercent;
    }

    public String displayName() {
        return displayName;
    }

    public double baseRate() {
        return baseRate;
    }

    public double feePercent() {
        return feePercent;
    }

    public static LoanProduct fromChoice(int choice) {
        return switch (choice) {
            case 1 -> HOME;
            case 2 -> CAR;
            case 3 -> PERSONAL;
            default -> throw new IllegalArgumentException("Invalid loan type.");
        };
    }
}

