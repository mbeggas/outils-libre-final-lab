package com.lab.pricing;

public class DiscountCalculator {
    public double calculateDiscount(double subtotal, CustomerType customerType, String discountCode) {
        double discountAmount = 0.0;

        if (customerType == CustomerType.VIP) {
            discountAmount = discountAmount + (subtotal * 0.05);
        }

        if (discountCode != null && discountCode.equalsIgnoreCase("SAVE10")) {
            discountAmount = discountAmount + (subtotal * 0.10);
        } else if (discountCode != null && discountCode.equalsIgnoreCase("SAVE20")) {
            discountAmount = discountAmount + (subtotal * 0.20);
        } else if (discountCode != null && discountCode.equalsIgnoreCase("SAVE5")) {
            discountAmount = discountAmount + (subtotal * 0.05);
        }

        return discountAmount;
    }
}
