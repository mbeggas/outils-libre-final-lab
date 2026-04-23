package com.lab.pricing;

import java.util.List;

public class PricingEngine {

    private final OrderCalculator orderCalculator = new OrderCalculator();
    private final DiscountService discountService = new DiscountService();
    private final TaxService taxService = new TaxService();

    /**
     * Calculate full pricing result.
     */
    public PriceResult calculate(List<Double> prices, List<Integer> quantities,
                                 String customerType, String discountCode) {
        double subtotal = orderCalculator.calculateSubtotal(prices, quantities);
        double discount = discountService.calculateDiscount(subtotal, customerType, discountCode);
        double afterDiscount = subtotal - discount;
        double tax = taxService.calculateTax(afterDiscount);
        double finalPrice = afterDiscount + tax;
        return new PriceResult(subtotal, discount, tax, finalPrice);
    }

    /**
     * Legacy method to keep existing JUnit tests working.
     */
    public double calc(List<Double> prices, List<Integer> quantities,
                       String customerType, String discountCode) {
        return calculate(prices, quantities, customerType, discountCode).finalPrice;
    }
}