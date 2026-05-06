package org.example;

public class PricingEngine {

    private final DiscountService discountService = new DiscountService();
    private final TaxService taxService = new TaxService();

    public OrderResult calculate(Order order) {
        double subtotal = order.subtotal();
        double discountedTotal = discountService.apply(subtotal, order.customerType(), order.discountCode());
        double discountAmount = subtotal - discountedTotal;
        double taxAmount = taxService.apply(discountedTotal);
        return new OrderResult(subtotal, discountAmount, taxAmount, discountedTotal + taxAmount);
    }
}
