package com.lab.pricing;

import java.util.HashMap;
import java.util.Map;

public class DiscountCalculator {

    static final double VIP_LOYALTY_RATE = 0.05;

    private static final Map<String, Double> PROMO_RATES = new HashMap<>();

    static {
        PROMO_RATES.put("SAVE5",  0.05);
        PROMO_RATES.put("SAVE10", 0.10);
        PROMO_RATES.put("SAVE15", 0.15);
        PROMO_RATES.put("SAVE20", 0.20);
    }

    public double calculate(double subtotal, String promoCode, CustomerType customerType) {
        double promoDiscount = applyPromoCode(subtotal, promoCode);
        double afterPromo = subtotal - promoDiscount;
        double loyaltyDiscount = applyLoyaltyDiscount(afterPromo, customerType);
        return promoDiscount + loyaltyDiscount;
    }

    public boolean isValidPromoCode(String promoCode) {
        if (promoCode == null || promoCode.isBlank()) return false;
        return PROMO_RATES.containsKey(promoCode.toUpperCase());
    }

    private double applyPromoCode(double subtotal, String promoCode) {
        if (promoCode == null || promoCode.isBlank()) return 0.0;
        String key = promoCode.toUpperCase();
        if (!PROMO_RATES.containsKey(key)) {
            throw new IllegalArgumentException("Unknown promo code: " + promoCode);
        }
        return subtotal * PROMO_RATES.get(key);
    }

    private double applyLoyaltyDiscount(double amount, CustomerType customerType) {
        if (customerType == CustomerType.VIP) {
            return amount * VIP_LOYALTY_RATE;
        }
        return 0.0;
    }
}
