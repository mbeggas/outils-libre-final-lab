package com.pricing;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BadPricingEngineTest {

    @Test
    void testRegularNoDiscount() {
        double[] prices = {10.0, 20.0};
        int[] qtys = {2, 1};
        double result = BadPricingEngine.calculate(prices, qtys, "REGULAR", "");
        // subtotal = 10*2 + 20*1 = 40, discount 0, tax 4, final = 44
        assertEquals(44.0, result, 0.001);
    }

    @Test
    void testVipWithSave10() {
        double[] prices = {100.0};
        int[] qtys = {1};
        double result = BadPricingEngine.calculate(prices, qtys, "VIP", "SAVE10");
        // subtotal 100, discount 10%+5%=15% => 15, taxable 85, tax 8.5, final 93.5
        assertEquals(93.5, result, 0.001);
    }

    @Test
    void testRegularWithSave20() {
        double[] prices = {50.0};
        int[] qtys = {2};
        double result = BadPricingEngine.calculate(prices, qtys, "REGULAR", "SAVE20");
        // subtotal 100, discount 20% => 20, taxable 80, tax 8, final 88
        assertEquals(88.0, result, 0.001);
    }

    @Test
    void testUnknownDiscountCode() {
        double[] prices = {50.0};
        int[] qtys = {2};
        double result = BadPricingEngine.calculate(prices, qtys, "REGULAR", "UNKNOWN");
        // subtotal 100, discount 0, tax 10, final 110
        assertEquals(110.0, result, 0.001);
    }
}
