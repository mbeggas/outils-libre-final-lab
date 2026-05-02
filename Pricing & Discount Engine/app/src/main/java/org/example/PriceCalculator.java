package org.example;

import java.util.Arrays;
import java.util.List;

public class PriceCalculator {

    public static double calculate(List<Double> prices, List<Integer> qty, String customerType, String discountCode) {
        double total = 0;

        for (int i = 0; i < prices.size(); i++) {
            total += prices.get(i) * qty.get(i);
        }

        // discount
        if (discountCode != null) {
            if (discountCode.equals("SAVE10")) {
                total = total - total * 0.1;
            } else if (discountCode.equals("SAVE20")) {
                total = total - total * 0.2;
            } else if (discountCode.equals("VIP")) {
                total = total - total * 0.3;
            }
        }

        // customer type
        if (customerType.equals("VIP")) {
            total = total - 50;
        }

        // tax
        total = total + total * 0.15;

        // weird extra logic 
        if (total > 1000) {
            total = total - 100;
        }

        return total;
    }

    public static void main(String[] args) {
        List<Double> prices = Arrays.asList(100.0, 50.0, 30.0);
        List<Integer> qty = Arrays.asList(1, 2, 3);

        double result = calculate(prices, qty, "VIP", "SAVE10");

        System.out.println("Final Price: " + result);
    }
}