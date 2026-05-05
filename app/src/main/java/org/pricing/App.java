package org.pricing;

public class App {
    public static void main(String[] args) {
        PricingEngine engine = new PricingEngine();

        Order order = new Order(
                new double[]{100.0, 50.0},
                new int[]{2, 1},
                CustomerType.REGULAR,
                "SAVE10"
        );

        PriceResult result = engine.calculate(order);

        System.out.println("Subtotal: " + result.getSubtotal());
        System.out.println("Discount: " + result.getDiscountAmount());
        System.out.println("Tax: " + result.getTax());
        System.out.println("Final Price: " + result.getFinalPrice());
    }
}