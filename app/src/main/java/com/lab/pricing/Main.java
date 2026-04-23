package com.lab.pricing;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        PricingEngine engine = new PricingEngine();
        double result = engine.calc(
            List.of(100.0, 50.0),
            List.of(2, 1),
            "VIP",
            "SAVE10"
        );
        System.out.println("Final price: " + result);
    }
}