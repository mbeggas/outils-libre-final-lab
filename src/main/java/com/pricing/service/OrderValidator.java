package com.pricing.service;

import com.pricing.model.Order;

/**
 * Service for validating orders before processing.
 */
public class OrderValidator {
    private static final double MINIMUM_ORDER_VALUE = 0.01;
    private static final double MAXIMUM_ORDER_VALUE = 1000000.0;

    /**
     * Validates an order for processing.
     * 
     * @param order The order to validate
     * @throws IllegalArgumentException if the order is invalid
     */
    public void validateOrder(Order order) throws IllegalArgumentException {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }

        if (order.getItems().isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one item");
        }

        double subtotal = order.getSubtotal();
        if (subtotal < MINIMUM_ORDER_VALUE) {
            throw new IllegalArgumentException("Order subtotal must be greater than $" + MINIMUM_ORDER_VALUE);
        }

        if (subtotal > MAXIMUM_ORDER_VALUE) {
            throw new IllegalArgumentException("Order subtotal exceeds maximum allowed value of $" + MAXIMUM_ORDER_VALUE);
        }
    }

    /**
     * Check if an order is valid.
     * 
     * @param order The order to check
     * @return true if valid, false otherwise
     */
    public boolean isValid(Order order) {
        try {
            validateOrder(order);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
