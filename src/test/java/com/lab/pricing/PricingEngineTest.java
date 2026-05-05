package com.lab.pricing;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PricingEngineTest {
    @Test
    void calculatesRegularCustomerWithSave10Code() {
        PricingEngine engine = new PricingEngine();

        PricingEngine.PriceResult result = engine.calculate(
                new double[]{100.00, 50.00},
                new int[]{2, 1},
                "REGULAR",
                "SAVE10"
        );

        assertEquals(250.00, result.subtotal);
        assertEquals(25.00, result.discountAmount);
        assertEquals(18.00, result.tax);
        assertEquals(243.00, result.finalPrice);
    }

    @Test
    void calculatesVipCustomerWithSave20Code() {
        PricingEngine engine = new PricingEngine();

        PricingEngine.PriceResult result = engine.calculate(
                new double[]{80.00, 20.00},
                new int[]{1, 1},
                "VIP",
                "SAVE20"
        );

        assertEquals(100.00, result.subtotal);
        assertEquals(25.00, result.discountAmount);
        assertEquals(6.00, result.tax);
        assertEquals(81.00, result.finalPrice);
    }

    @Test
    void ignoresUnknownDiscountCode() {
        PricingEngine engine = new PricingEngine();

        PricingEngine.PriceResult result = engine.calculate(
                new double[]{10.00},
                new int[]{3},
                "REGULAR",
                "UNKNOWN"
        );

        assertEquals(30.00, result.subtotal);
        assertEquals(0.00, result.discountAmount);
        assertEquals(2.40, result.tax);
        assertEquals(32.40, result.finalPrice);
    }

    @Test
    void rejectsMismatchedPricesAndQuantities() {
        PricingEngine engine = new PricingEngine();

        assertThrows(
                IllegalArgumentException.class,
                () -> engine.calculate(new double[]{10.00, 15.00}, new int[]{1}, "REGULAR", "SAVE10")
        );
    }
}
