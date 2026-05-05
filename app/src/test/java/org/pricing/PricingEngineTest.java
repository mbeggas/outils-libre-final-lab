package org.pricing;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PricingEngineTest {

    @Test
    void testRegularCustomerDiscount() {

        PricingEngine engine = new PricingEngine();

        Order order = new Order(
                new double[]{100.0, 50.0},
                new int[]{2, 1},
                CustomerType.REGULAR,
                "SAVE10"
        );

        PriceResult result = engine.calculate(order);

        assertEquals(250.0, result.getSubtotal());
        assertEquals(25.0, result.getDiscountAmount());
        assertEquals(42.75, result.getTax());
        assertEquals(267.75, result.getFinalPrice());
    }
    @Test
void testVipCustomerDiscount() {

    PricingEngine engine = new PricingEngine();

    Order order = new Order(
            new double[]{100.0},
            new int[]{1},
            CustomerType.VIP,
            "SAVE20"
    );

    PriceResult result = engine.calculate(order);

    assertEquals(100.0, result.getSubtotal());
    assertEquals(25.0, result.getDiscountAmount());
    assertEquals(14.25, result.getTax());
    assertEquals(89.25, result.getFinalPrice());
}

}