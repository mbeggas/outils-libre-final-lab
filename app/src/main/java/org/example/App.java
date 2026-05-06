package org.example;

public class App {

    public static double calculate(double[] prices, int[] qty, String type, String code) {
        Order order = Order.of(prices, qty, type, code);
        OrderResult result = new PricingEngine().calculate(order);
        return result.total();
    }

    public static void main(String[] args) {
        System.out.println("Pricing Engine ready.");
    }
}