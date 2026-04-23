package com.lab.pricing;

public class PriceResult {
    public final double subtotal;
    public final double discountAmount;
    public final double tax;
    public final double finalPrice;

    public PriceResult(double subtotal, double discountAmount, double tax, double finalPrice) {
        this.subtotal = subtotal;
        this.discountAmount = discountAmount;
        this.tax = tax;
        this.finalPrice = finalPrice;
    }

    @Override
    public String toString() {
        return String.format("Subtotal: %.2f | Discount: %.2f | Tax: %.2f | Final: %.2f",
                subtotal, discountAmount, tax, finalPrice);
    }
}