package com.lab.pricing;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PricingEngineTest {

    private PricingEngine engine;

    @BeforeEach
    void setUp() {
        engine = new PricingEngine();
    }

    @Test
    void testRegularCustomerNoDiscount() {
        double result = engine.calc(List.of(100.0, 50.0), List.of(2, 1), "REGULAR", null);
        assertEquals(287.5, result, 0.01);
    }

    @Test
    void testSave10Discount() {
        double result = engine.calc(List.of(200.0), List.of(1), "REGULAR", "SAVE10");
        assertEquals(207.0, result, 0.01);
    }

    @Test
    void testVipCustomerExtraDiscount() {
        double result = engine.calc(List.of(100.0), List.of(1), "VIP", null);
        assertEquals(109.25, result, 0.01);
    }

    @Test
    void testVipWithSave20() {
        double result = engine.calc(List.of(100.0), List.of(1), "VIP", "SAVE20");
        assertEquals(86.25, result, 0.01);
    }
}