package org.example;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class PriceCalculatorTest {

    @Test
    void testRegularNoDiscount() {
        List<Double> prices = Arrays.asList(100.0);
        List<Integer> qty = Arrays.asList(1);

        double result = PriceCalculator.calculate(prices, qty, "REGULAR", null);

        // subtotal = 100
        // tax = 15% → 115
        assertEquals(115.0, result, 0.01);
    }

    @Test
    void testSave10Discount() {
        List<Double> prices = Arrays.asList(100.0);
        List<Integer> qty = Arrays.asList(1);

        double result = PriceCalculator.calculate(prices, qty, "REGULAR", "SAVE10");

        // subtotal = 100
        // discount 10% → 90
        // tax → 103.5
        assertEquals(103.5, result, 0.01);
    }

    @Test
    void testSave20Discount() {
        List<Double> prices = Arrays.asList(200.0);
        List<Integer> qty = Arrays.asList(1);

        double result = PriceCalculator.calculate(prices, qty, "REGULAR", "SAVE20");

        // 200 → 160 → +15% = 184
        assertEquals(184.0, result, 0.01);
    }

    @Test
    void testVipCustomerExtraDiscount() {
        List<Double> prices = Arrays.asList(200.0);
        List<Integer> qty = Arrays.asList(1);

        double result = PriceCalculator.calculate(prices, qty, "VIP", null);

        // 200 - 50 = 150
        // tax → 172.5
        assertEquals(172.5, result, 0.01);
    }

    @Test
    void testVipDiscountCode() {
        List<Double> prices = Arrays.asList(100.0);
        List<Integer> qty = Arrays.asList(1);

        double result = PriceCalculator.calculate(prices, qty, "REGULAR", "VIP");

        // 100 → 70 → +15% = 80.5
        assertEquals(80.5, result, 0.01);
    }

    @Test
    void testLargeAmountExtraReduction() {
        List<Double> prices = Arrays.asList(1000.0);
        List<Integer> qty = Arrays.asList(1);

        double result = PriceCalculator.calculate(prices, qty, "REGULAR", null);

        // 1000 + 15% = 1150 → -100 = 1050
        assertEquals(1050.0, result, 0.01);
    }

    @Test
    void testMultipleItems() {
        List<Double> prices = Arrays.asList(100.0, 50.0);
        List<Integer> qty = Arrays.asList(1, 2);

        double result = PriceCalculator.calculate(prices, qty, "REGULAR", "SAVE10");

        // subtotal = 100 + 100 = 200
        // discount → 180
        // tax → 207
        assertEquals(207.0, result, 0.01);
    }
}