package com.lab.pricing;

public class PriceBreakdown {

    private final double subtotal;
    private final double discountAmount;
    private final double taxAmount;
    private final double finalPrice;

    public PriceBreakdown(double subtotal, double discountAmount,
                          double taxAmount, double finalPrice) {
        this.subtotal       = subtotal;
        this.discountAmount = discountAmount;
        this.taxAmount      = taxAmount;
        this.finalPrice     = finalPrice;
    }

    public double getSubtotal() { return subtotal; }
    public double getDiscountAmount() { return discountAmount; }
    public double getTaxAmount() { return taxAmount; }
    public double getFinalPrice() { return finalPrice; }

    @Override
    public String toString() {
        return String.format(
            "PriceBreakdown{subtotal=%.2f, discount=%.2f, tax=%.2f, final=%.2f}",
            subtotal, discountAmount, taxAmount, finalPrice);
    }
}
