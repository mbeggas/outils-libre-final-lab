package com.example;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PricingEngineTest {

    @Test
    public void testCalculation() {

        PricingEngine engine = new PricingEngine();

        double result = engine.calculate(
                List.of(10.0, 20.0),
                List.of(1, 2),
                "VIP",
                "SAVE10"
        );

        // subtotal = 10 + 40 = 50
        // discount = 5 + 2.5 = 7.5
        // tax = (50 - 7.5) * 0.2 = 8.5
        // final = 50 - 7.5 + 8.5 = 51

        assertEquals(51, result, 0.01);
    }
}