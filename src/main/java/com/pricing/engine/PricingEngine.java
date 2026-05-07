package com.pricing.engine;

import com.pricing.model.CustomerType;
import com.pricing.model.Order;
import com.pricing.model.PricingResult;
import com.pricing.service.DiscountService;
import com.pricing.service.OrderValidator;
import com.pricing.service.TaxService;

/**
 * Main pricing engine that orchestrates discount, tax, and validation services.
 * 
 * This engine calculates the final price of an order based on:
 * - Item prices and quantities
 * - Customer type (REGULAR or VIP)
 * - Discount codes
 * - Applicable taxes
 */
public class PricingEngine {
    private final DiscountService discountService;
    private final TaxService taxService;
    private final OrderValidator orderValidator;

    public PricingEngine() {
        this.discountService = new DiscountService();
        this.taxService = new TaxService();
        this.orderValidator = new OrderValidator();
    }

    /**
     * Calculates the final price for an order.
     * 
     * @param order The order to process
     * @return PricingResult containing subtotal, discount, tax, and final price
     * @throws IllegalArgumentException if the order is invalid
     */
    public PricingResult calculatePrice(Order order) {
        // Validate the order
        orderValidator.validateOrder(order);

        // Get subtotal
        double subtotal = order.getSubtotal();

        // Calculate discount
        boolean isVip = order.getCustomerType() == CustomerType.VIP;
        double vipMultiplier = order.getCustomerType().getDiscountMultiplier();
        double discountAmount = discountService.calculateTotalDiscount(
                subtotal,
                order.getDiscountCode(),
                vipMultiplier
        );

        // Calculate amount after discount
        double afterDiscount = subtotal - discountAmount;

        // Calculate tax
        double tax = taxService.calculateTax(afterDiscount, isVip);

        // Calculate final price
        double finalPrice = afterDiscount + tax;

        return new PricingResult(subtotal, discountAmount, tax, finalPrice);
    }

    /**
     * Batch process multiple orders.
     * 
     * @param orders Array of orders to process
     * @return Array of pricing results
     */
    public PricingResult[] batchCalculatePrice(Order[] orders) {
        PricingResult[] results = new PricingResult[orders.length];
        for (int i = 0; i < orders.length; i++) {
            results[i] = calculatePrice(orders[i]);
        }
        return results;
    }
}
