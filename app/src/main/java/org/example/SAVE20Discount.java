package org.example;

public class SAVE20Discount implements DiscountStrategy {

    @Override
    public double apply(double amount) {
        return amount * 0.8;
    }
}
