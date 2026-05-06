package org.example;

public class DiscountService {

    public double apply(double amount, CustomerType customerType, DiscountCode discountCode) {
        if (customerType == CustomerType.VIP) {
            amount *= 0.8;
        }

        amount = discountCode.strategy().apply(amount);
        return amount;
    }
}