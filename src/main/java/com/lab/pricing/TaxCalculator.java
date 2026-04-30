package com.lab.pricing;

public class TaxCalculator {

    public static final double DEFAULT_TAX_RATE = 0.085;

    private final double taxRate;

    public TaxCalculator() {
        this(DEFAULT_TAX_RATE);
    }

    public TaxCalculator(double taxRate) {
        if (taxRate < 0 || taxRate > 1) {
            throw new IllegalArgumentException("Tax rate must be between 0 and 1, got: " + taxRate);
        }
        this.taxRate = taxRate;
    }

    public double calculate(double taxableAmount) {
        if (taxableAmount < 0) {
            throw new IllegalArgumentException("Taxable amount cannot be negative");
        }
        return taxableAmount * taxRate;
    }

    public double getTaxRate() {
        return taxRate;
    }
}
