package com.lab.pricing;

public class DiscountService {

    private static final double VIP_DISCOUNT = 0.05;

    public double calculateDiscount(double subtotal, String customerType, String discountCode) {
        double discount = getCodeDiscount(subtotal, discountCode);
        discount += getCustomerDiscount(subtotal, customerType);
        return discount;
    }

    private double getCodeDiscount(double subtotal, String code) {
        if (code == null) return 0;
        switch (code) {
            case "SAVE10": return subtotal * 0.10;
            case "SAVE20": return subtotal * 0.20;
            case "SAVE30": return subtotal * 0.30;
            default: return 0;
        }
    }

    private double getCustomerDiscount(double subtotal, String customerType) {
        if ("VIP".equalsIgnoreCase(customerType)) {
            return subtotal * VIP_DISCOUNT;
        }
        return 0;
    }
}