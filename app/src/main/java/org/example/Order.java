package org.example;

public record Order(double[] prices, int[] quantities, CustomerType customerType, DiscountCode discountCode) {

    public Order {
        if (prices == null || quantities == null) {
            throw new IllegalArgumentException("Prices and quantities are required");
        }
        if (prices.length != quantities.length) {
            throw new IllegalArgumentException("Prices and quantities must have the same length");
        }

        for (double price : prices) {
            if (price < 0) {
                throw new IllegalArgumentException("Prices must be non-negative");
            }
        }
        for (int quantity : quantities) {
            if (quantity < 0) {
                throw new IllegalArgumentException("Quantities must be non-negative");
            }
        }

        prices = prices.clone();
        quantities = quantities.clone();
    }

    public static Order of(double[] prices, int[] quantities, String customerType, String discountCode) {
        return new Order(prices, quantities, CustomerType.from(customerType), DiscountCode.from(discountCode));
    }

    public double subtotal() {
        double subtotal = 0;
        for (int i = 0; i < prices.length; i++) {
            subtotal += prices[i] * quantities[i];
        }
        return subtotal;
    }
}
