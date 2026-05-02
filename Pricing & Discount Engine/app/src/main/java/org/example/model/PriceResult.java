package org.example.model;

public class PriceResult {

    private double subtotal;
    private double discount;
    private double tax;
    private double finalPrice;

    public PriceResult(double subtotal, double discount, double tax, double finalPrice) {
        this.subtotal = subtotal;
        this.discount = discount;
        this.tax = tax;
        this.finalPrice = finalPrice;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getDiscount() {
        return discount;
    }

    public double getTax() {
        return tax;
    }

    public double getFinalPrice() {
        return finalPrice;
    }
}