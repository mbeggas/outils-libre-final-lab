package com.lab.pricing;

import java.util.List;

public class OrderCalculator {

    public double calculateSubtotal(List<Double> prices, List<Integer> quantities) {
        if (prices.size() != quantities.size()) {
            throw new IllegalArgumentException("Prices and quantities lists must have same size");
        }
        double subtotal = 0.0;
        for (int i = 0; i < prices.size(); i++) {
            subtotal += prices.get(i) * quantities.get(i);
        }
        return subtotal;
    }
}