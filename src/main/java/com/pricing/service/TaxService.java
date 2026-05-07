package com.pricing.service;

/**
 * Service responsible for calculating tax on orders.
 */
public class TaxService {
    private static final double DEFAULT_TAX_RATE = 0.10;  // 10% tax
    private static final double REDUCED_TAX_RATE = 0.05;  // 5% tax for VIP customers

    /**
     * Calculates tax on the after-discount amount.
     * 
     * @param amount The amount to apply tax to
     * @param isVip Whether the customer is VIP (affects tax rate)
     * @return The tax amount
     */
    public double calculateTax(double amount, boolean isVip) {
        double taxRate = isVip ? REDUCED_TAX_RATE : DEFAULT_TAX_RATE;
        return amount * taxRate;
    }

    /**
     * Get the effective tax rate based on customer type.
     * 
     * @param isVip Whether the customer is VIP
     * @return The tax rate (as a decimal, e.g., 0.10 for 10%)
     */
    public double getTaxRate(boolean isVip) {
        return isVip ? REDUCED_TAX_RATE : DEFAULT_TAX_RATE;
    }
}
