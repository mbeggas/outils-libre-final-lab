package com.lab.pricing;

import java.util.List;

// BAD CODE - intentionally poor design for refactoring exercise
public class PricingEngine_bad {

    public double calc(List<Double> prices, List<Integer> quantities,
                       String customerType, String discountCode) {

        double total = 0;
        for (int i = 0; i < prices.size(); i++) {
            total = total + (prices.get(i) * quantities.get(i));
        }

        double discount = 0;
        if (discountCode != null) {
            if (discountCode.equals("SAVE10")) {
                discount = total * 0.10;
            } else if (discountCode.equals("SAVE20")) {
                discount = total * 0.20;
            } else if (discountCode.equals("SAVE30")) {
                discount = total * 0.30;
            }
        }

        if (customerType.equals("VIP")) {
            discount = discount + (total * 0.05);
        }

        double afterDiscount = total - discount;
        double tax = afterDiscount * 0.15;
        double finalPrice = afterDiscount + tax;
        return finalPrice;
    }
}