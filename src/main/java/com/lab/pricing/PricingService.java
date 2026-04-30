package com.lab.pricing;

import java.util.List;

public class PricingService {

    private final DiscountCalculator discountCalculator;
    private final TaxCalculator      taxCalculator;

    public PricingService() {
        this(new DiscountCalculator(), new TaxCalculator());
    }

    public PricingService(DiscountCalculator discountCalculator, TaxCalculator taxCalculator) {
        this.discountCalculator = discountCalculator;
        this.taxCalculator      = taxCalculator;
    }

    public PriceBreakdown calculatePrice(List<OrderItem> items,
                                         CustomerType customerType,
                                         String promoCode) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one item");
        }

        double subtotal       = items.stream().mapToDouble(OrderItem::getLineTotal).sum();
        double discountAmount = discountCalculator.calculate(subtotal, promoCode, customerType);
        double afterDiscount  = subtotal - discountAmount;
        double taxAmount      = taxCalculator.calculate(afterDiscount);
        double finalPrice     = afterDiscount + taxAmount;

        return new PriceBreakdown(subtotal, discountAmount, taxAmount, finalPrice);
    }
}
