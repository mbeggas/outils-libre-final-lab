package com.pricing;

import com.pricing.enums.CustomerType;
import com.pricing.model.LineItem;
import com.pricing.model.Order;
import com.pricing.service.PricingService;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class PricingServiceTest {
    private final PricingService service = new PricingService();

    @Test
    void testRegularNoDiscount() {
        Order order = new Order(
                List.of(new LineItem(10, 2), new LineItem(20, 1)),
                CustomerType.REGULAR, "");
        PricingService.PricingResult result = service.calculateFinalPrice(order);
        assertEquals(40.0, result.subtotal, 0.001);
        assertEquals(0.0, result.discount, 0.001);
        assertEquals(4.0, result.tax, 0.001);
        assertEquals(44.0, result.finalPrice, 0.001);
    }

    @Test
    void testVipWithSave10() {
        Order order = new Order(
                List.of(new LineItem(100, 1)),
                CustomerType.VIP, "SAVE10");
        PricingService.PricingResult result = service.calculateFinalPrice(order);
        assertEquals(100.0, result.subtotal, 0.001);
        assertEquals(15.0, result.discount, 0.001);
        assertEquals(8.5, result.tax, 0.001);
        assertEquals(93.5, result.finalPrice, 0.001);
    }

    @Test
    void testRegularWithSave20() {
        Order order = new Order(
                List.of(new LineItem(50, 2)),
                CustomerType.REGULAR, "SAVE20");
        PricingService.PricingResult result = service.calculateFinalPrice(order);
        assertEquals(100.0, result.subtotal, 0.001);
        assertEquals(20.0, result.discount, 0.001);
        assertEquals(8.0, result.tax, 0.001);
        assertEquals(88.0, result.finalPrice, 0.001);
    }

    @Test
    void testUnknownDiscountCode() {
        Order order = new Order(
                List.of(new LineItem(50, 2)),
                CustomerType.REGULAR, "UNKNOWN");
        PricingService.PricingResult result = service.calculateFinalPrice(order);
        assertEquals(100.0, result.subtotal, 0.001);
        assertEquals(0.0, result.discount, 0.001);
        assertEquals(10.0, result.tax, 0.001);
        assertEquals(110.0, result.finalPrice, 0.001);
    }

    @Test
    void testVipCapAt30Percent() {
        Order order = new Order(
                List.of(new LineItem(100, 1)),
                CustomerType.VIP, "SAVE20");
        PricingService.PricingResult result = service.calculateFinalPrice(order);
        // VIP + SAVE20 = 25%, capped at 30% => 25% applied
        assertEquals(100.0, result.subtotal, 0.001);
        assertEquals(25.0, result.discount, 0.001);
    }
}
