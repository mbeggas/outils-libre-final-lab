package com.example;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PricingServiceTest {

    @Test
    public void testFinalPrice() {

        PricingService service = new PricingService();

        Order order = new Order(
                List.of(10.0, 20.0),
                List.of(1, 2)
        );

        double result = service.calculateFinalPrice(
                order,
                CustomerType.VIP,
                "SAVE10"
        );

        assertEquals(51, result, 0.01);
    }
}