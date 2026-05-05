package com.lab.pricing;

public class PricingEngine {
    private final DiscountCalculator discountCalculator = new DiscountCalculator();
    private final TaxCalculator taxCalculator = new TaxCalculator();

    public PriceResult calculate(double[] itemPrices, int[] quantities, String customerType, String discountCode) {
        if (itemPrices == null || quantities == null) {
            throw new IllegalArgumentException("Item prices and quantities are required");
        }

        if (itemPrices.length != quantities.length) {
            throw new IllegalArgumentException("Item prices and quantities must have the same length");
        }

        double subtotal = 0.0;
        for (int i = 0; i < itemPrices.length; i++) {
            if (itemPrices[i] < 0) {
                throw new IllegalArgumentException("Item prices cannot be negative");
            }
            if (quantities[i] < 0) {
                throw new IllegalArgumentException("Quantities cannot be negative");
            }
            subtotal = subtotal + (itemPrices[i] * quantities[i]);
        }

        CustomerType type = CustomerType.from(customerType);
        double discountAmount = discountCalculator.calculateDiscount(subtotal, type, discountCode);

        double taxableAmount = subtotal - discountAmount;
        double tax = taxCalculator.calculateTax(taxableAmount);
        double finalPrice = taxableAmount + tax;

        return new PriceResult(
                roundToMoney(subtotal),
                roundToMoney(discountAmount),
                roundToMoney(tax),
                roundToMoney(finalPrice)
        );
    }

    private static double roundToMoney(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
