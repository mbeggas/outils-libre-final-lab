package org.example.service;

import org.example.enums.CustomerType;
import org.example.enums.DiscountCode;

public class DiscountService {

    public double applyDiscount(double amount, DiscountCode code) {

        if (code == null) return amount;

        switch (code) {
            case SAVE10:
                return amount * 0.9;
            case SAVE20:
                return amount * 0.8;
            case VIP:
                return amount * 0.7;
            default:
                return amount;
        }
    }

    public double applyCustomerDiscount(double amount, CustomerType type) {

        if (type == CustomerType.VIP) {
            return amount - 50;
        }

        return amount;
    }
}