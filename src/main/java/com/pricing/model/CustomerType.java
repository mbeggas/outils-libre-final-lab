package com.pricing.model;

/**
 * Enum representing different customer types.
 * Different customer types receive different discount rates.
 */
public enum CustomerType {
    REGULAR(1.0),      // No VIP discount
    VIP(0.85);         // VIP gets 15% discount on applicable items

    private final double discountMultiplier;

    CustomerType(double discountMultiplier) {
        this.discountMultiplier = discountMultiplier;
    }

    public double getDiscountMultiplier() {
        return discountMultiplier;
    }
}
