package com.pricing.model;

/**
 * Represents the final pricing calculation result.
 */
public class PricingResult {
    private double subtotal;
    private double discountAmount;
    private double tax;
    private double finalPrice;

    public PricingResult(double subtotal, double discountAmount, double tax, double finalPrice) {
        this.subtotal = subtotal;
        this.discountAmount = discountAmount;
        this.tax = tax;
        this.finalPrice = finalPrice;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getDiscountAmount() {
        return discountAmount;
    }

    public double getTax() {
        return tax;
    }

    public double getFinalPrice() {
        return finalPrice;
    }

    @Override
    public String toString() {
        return String.format(
                "Pricing Result:\n" +
                "  Subtotal: $%.2f\n" +
                "  Discount: -$%.2f\n" +
                "  Tax: $%.2f\n" +
                "  Final Price: $%.2f",
                subtotal, discountAmount, tax, finalPrice
        );
    }
}
