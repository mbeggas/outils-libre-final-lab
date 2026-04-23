package com.lab.pricing;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        if (args.length == 4) {
            // وضع الاختبارات التكاملية: نقرأ الأرقام من args
            try {
                List<Double> prices = parsePrices(args[0]);
                List<Integer> quantities = parseQuantities(args[1]);
                String customerType = args[2];
                String discountCode = "null".equals(args[3]) ? null : args[3];
                PricingEngine engine = new PricingEngine();
                PriceResult result = engine.calculate(prices, quantities, customerType, discountCode);
                System.out.println(result);
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        } else {
            // وضع العرض التوضيحي (بدون معطيات)
            PricingEngine engine = new PricingEngine();
            PriceResult result = engine.calculate(
                List.of(100.0, 50.0),
                List.of(2, 1),
                "VIP",
                "SAVE10"
            );
            System.out.println(result);
        }
    }

    private static List<Double> parsePrices(String raw) {
        String cleaned = raw.replaceAll("[\\[\\]]", "");
        if (cleaned.isBlank()) return List.of();
        return Arrays.stream(cleaned.split(","))
                .map(String::trim)
                .map(Double::parseDouble)
                .collect(Collectors.toList());
    }

    private static List<Integer> parseQuantities(String raw) {
        String cleaned = raw.replaceAll("[\\[\\]]", "");
        if (cleaned.isBlank()) return List.of();
        return Arrays.stream(cleaned.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }
}