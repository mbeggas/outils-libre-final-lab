package com.pricing.service;

import java.util.HashMap;
import java.util.Map;

/**
 * Service responsible for calculating discounts based on discount codes and customer type.
 */
public class DiscountService {
    private static final Map<String, Double> DISCOUNT_CODES = new HashMap<>();

    static {
        DISCOUNT_CODES.put("SAVE10", 0.10);
        DISCOUNT_CODES.put("SAVE15", 0.15);
        DISCOUNT_CODES.put("SAVE20", 0.20);
        DISCOUNT_CODES.put("SAVE25", 0.25);
    }

    /**
     * Calculates the discount amount based on the discount code and subtotal.
     * 
     * @param subtotal The order subtotal
     * @param discountCode The discount code (e.g., "SAVE10")
     * @return The discount amount in dollars
     */
    public double calculateDiscount(double subtotal, String discountCode) {
        if (discountCode == null || discountCode.isEmpty()) {
            return 0.0;
        }

        Double discountRate = DISCOUNT_CODES.get(discountCode);
        if (discountRate == null) {
            return 0.0;
        }

        return subtotal * discountRate;
    }

    /**
     * Applies both code-based discount and customer type VIP discount.
     * 
     * @param subtotal The order subtotal
     * @param discountCode The discount code
     * @param vipMultiplier The VIP discount multiplier (1.0 for regular, 0.85 for VIP)
     * @return The total discount amount
     */
    public double calculateTotalDiscount(double subtotal, String discountCode, double vipMultiplier) {
        double codeDiscount = calculateDiscount(subtotal, discountCode);
        double afterCodeDiscount = subtotal - codeDiscount;
        
        // Apply VIP discount to the remaining amount
        double vipDiscount = afterCodeDiscount * (1.0 - vipMultiplier);
        
        return codeDiscount + vipDiscount;
    }

    /**
     * Check if a discount code is valid.
     * 
     * @param discountCode The discount code to validate
     * @return true if the code is valid, false otherwise
     */
    public boolean isValidCode(String discountCode) {
        return discountCode != null && DISCOUNT_CODES.containsKey(discountCode);
    }
}
