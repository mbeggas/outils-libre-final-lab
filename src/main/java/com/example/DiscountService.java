package com.example;

public class DiscountService {

    public double calculateDiscount(double subtotal, String code, CustomerType type) {

        double discount = 0;

        if ("SAVE10".equals(code)) {
            discount += subtotal * 0.1;
        } else if ("SAVE20".equals(code)) {
            discount += subtotal * 0.2;
        }

        if (type == CustomerType.VIP) {
            discount += subtotal * 0.05;
        }

        return discount;
    }
}