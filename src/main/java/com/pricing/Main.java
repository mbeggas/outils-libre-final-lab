package com.pricing;

import com.pricing.engine.PricingEngine;
import com.pricing.model.CustomerType;
import com.pricing.model.Item;
import com.pricing.model.Order;
import com.pricing.model.PricingResult;

/**
 * Main class demonstrating the PricingEngine functionality.
 */
public class Main {
    public static void main(String[] args) {
        PricingEngine engine = new PricingEngine();

        // Example 1: Regular customer without discount
        System.out.println("=== Example 1: Regular Customer (No Discount) ===");
        Order order1 = new Order(CustomerType.REGULAR, "");
        order1.addItem(new Item("Laptop", 999.99, 1));
        order1.addItem(new Item("Mouse", 29.99, 2));
        PricingResult result1 = engine.calculatePrice(order1);
        System.out.println(result1);
        System.out.println();

        // Example 2: Regular customer with SAVE20 code
        System.out.println("=== Example 2: Regular Customer (SAVE20 Code) ===");
        Order order2 = new Order(CustomerType.REGULAR, "SAVE20");
        order2.addItem(new Item("Monitor", 399.99, 1));
        order2.addItem(new Item("Keyboard", 79.99, 1));
        PricingResult result2 = engine.calculatePrice(order2);
        System.out.println(result2);
        System.out.println();

        // Example 3: VIP customer without discount code
        System.out.println("=== Example 3: VIP Customer (No Code) ===");
        Order order3 = new Order(CustomerType.VIP, "");
        order3.addItem(new Item("Gaming Chair", 299.99, 1));
        PricingResult result3 = engine.calculatePrice(order3);
        System.out.println(result3);
        System.out.println();

        // Example 4: VIP customer with SAVE15 code
        System.out.println("=== Example 4: VIP Customer (SAVE15 Code) ===");
        Order order4 = new Order(CustomerType.VIP, "SAVE15");
        order4.addItem(new Item("USB-C Hub", 49.99, 3));
        PricingResult result4 = engine.calculatePrice(order4);
        System.out.println(result4);
    }
}
