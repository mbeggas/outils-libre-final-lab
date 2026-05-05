package org.pricing;

public class PricingEngine {

    private static final double TAX_RATE = 0.19;

    public PriceResult calculate(Order order) {

        double subtotal = calculateSubtotal(order);

        double discount = calculateDiscount(order, subtotal);

        double afterDiscount = subtotal - discount;

        double tax = afterDiscount * TAX_RATE;

        double finalPrice = afterDiscount + tax;

        return new PriceResult(
                subtotal,
                discount,
                tax,
                finalPrice
        );
    }

    private double calculateSubtotal(Order order) {

        double subtotal = 0;

        double[] prices = order.getPrices();
        int[] quantities = order.getQuantities();

        for (int i = 0; i < prices.length; i++) {
            subtotal += prices[i] * quantities[i];
        }

        return subtotal;
    }

    private double calculateDiscount(Order order,
                                     double subtotal) {

        double discount = 0;

        if (order.getCustomerType() == CustomerType.VIP) {
            discount += subtotal * 0.05;
        }

        String code = order.getDiscountCode();

        if ("SAVE10".equals(code)) {
            discount += subtotal * 0.10;
        }

        if ("SAVE20".equals(code)) {
            discount += subtotal * 0.20;
        }

        return discount;
    }
}