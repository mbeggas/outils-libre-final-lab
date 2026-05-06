package org.example;

public class DiscountService {

    public double apply(double amount, CustomerType customerType, DiscountCode discountCode) {
        amount = customerType.discountStrategy().apply(amount);
        return discountCode.strategy().apply(amount);
    }
}