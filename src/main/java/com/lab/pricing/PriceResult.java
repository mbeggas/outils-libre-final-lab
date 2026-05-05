package com.lab.pricing;

import java.util.Locale;

public class PriceResult {
    public double subtotal;
    public double discountAmount;
    public double tax;
    public double finalPrice;

    public PriceResult(double subtotal, double discountAmount, double tax, double finalPrice) {
        this.subtotal = subtotal;
        this.discountAmount = discountAmount;
        this.tax = tax;
        this.finalPrice = finalPrice;
    }

    public String toJson() {
        return String.format(
                Locale.US,
                "{\"subtotal\":%.2f,\"discountAmount\":%.2f,\"tax\":%.2f,\"finalPrice\":%.2f}",
                subtotal,
                discountAmount,
                tax,
                finalPrice
        );
    }
}
