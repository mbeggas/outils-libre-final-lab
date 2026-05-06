package com.example;

public class PricingService {

    private final DiscountService discountService = new DiscountService();
    private final TaxService taxService = new TaxService();

    public double calculateFinalPrice(Order order,
                                      CustomerType type,
                                      String discountCode) {

        double subtotal = calculateSubtotal(order);

        double discount = discountService.calculateDiscount(subtotal, discountCode, type);

        double taxedAmount = subtotal - discount;
        double tax = taxService.calculateTax(taxedAmount);

        return taxedAmount + tax;
    }

    private double calculateSubtotal(Order order) {
        double total = 0;

        for (int i = 0; i < order.getPrices().size(); i++) {
            total += order.getPrices().get(i) * order.getQuantities().get(i);
        }

        return total;
    }
}