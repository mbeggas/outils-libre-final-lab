package com.pricing;

import com.pricing.engine.PricingEngine;
import com.pricing.model.CustomerType;
import com.pricing.model.Item;
import com.pricing.model.Order;
import com.pricing.model.PricingResult;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Unit tests for the PricingEngine with comprehensive test cases.
 */
public class PricingEngineTest {
    private PricingEngine engine;

    @Before
    public void setUp() {
        engine = new PricingEngine();
    }

    @Test
    public void testRegularCustomerNoDiscount() {
        Order order = new Order(CustomerType.REGULAR, "");
        order.addItem(new Item("Widget", 100.0, 1));

        PricingResult result = engine.calculatePrice(order);

        assertEquals(100.0, result.getSubtotal(), 0.01);
        assertEquals(0.0, result.getDiscountAmount(), 0.01);
        assertEquals(10.0, result.getTax(), 0.01);  // 10% tax
        assertEquals(110.0, result.getFinalPrice(), 0.01);
    }

    @Test
    public void testRegularCustomerWithSave10Code() {
        Order order = new Order(CustomerType.REGULAR, "SAVE10");
        order.addItem(new Item("Widget", 100.0, 1));

        PricingResult result = engine.calculatePrice(order);

        assertEquals(100.0, result.getSubtotal(), 0.01);
        assertEquals(10.0, result.getDiscountAmount(), 0.01);  // 10% discount
        assertEquals(9.0, result.getTax(), 0.01);  // 10% tax on $90
        assertEquals(99.0, result.getFinalPrice(), 0.01);
    }

    @Test
    public void testVIPCustomerNoDiscount() {
        Order order = new Order(CustomerType.VIP, "");
        order.addItem(new Item("Widget", 100.0, 1));

        PricingResult result = engine.calculatePrice(order);

        assertEquals(100.0, result.getSubtotal(), 0.01);
        assertEquals(15.0, result.getDiscountAmount(), 0.01);  // 15% VIP discount
        assertEquals(8.5, result.getTax(), 0.01);  // 5% tax for VIP
        assertEquals(93.5, result.getFinalPrice(), 0.01);
    }

    @Test
    public void testVIPCustomerWithSave20Code() {
        Order order = new Order(CustomerType.VIP, "SAVE20");
        order.addItem(new Item("Widget", 100.0, 1));

        PricingResult result = engine.calculatePrice(order);

        assertEquals(100.0, result.getSubtotal(), 0.01);
        // 20% code discount + 15% VIP discount = 35% total
        assertEquals(35.0, result.getDiscountAmount(), 0.01);
        assertEquals(3.25, result.getTax(), 0.01);  // 5% tax on $65
        assertEquals(68.25, result.getFinalPrice(), 0.01);
    }

    @Test
    public void testMultipleItems() {
        Order order = new Order(CustomerType.REGULAR, "SAVE10");
        order.addItem(new Item("Widget", 50.0, 2));
        order.addItem(new Item("Gadget", 75.0, 1));

        PricingResult result = engine.calculatePrice(order);

        assertEquals(175.0, result.getSubtotal(), 0.01);
        assertEquals(17.5, result.getDiscountAmount(), 0.01);
        assertEquals(15.75, result.getTax(), 0.01);
        assertEquals(173.25, result.getFinalPrice(), 0.01);
    }

    @Test
    public void testInvalidDiscountCode() {
        Order order = new Order(CustomerType.REGULAR, "INVALID");
        order.addItem(new Item("Widget", 100.0, 1));

        PricingResult result = engine.calculatePrice(order);

        assertEquals(100.0, result.getSubtotal(), 0.01);
        assertEquals(0.0, result.getDiscountAmount(), 0.01);  // Invalid code ignored
        assertEquals(10.0, result.getTax(), 0.01);
        assertEquals(110.0, result.getFinalPrice(), 0.01);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEmptyOrder() {
        Order order = new Order(CustomerType.REGULAR, "");
        engine.calculatePrice(order);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNullOrder() {
        engine.calculatePrice(null);
    }

    @Test
    public void testBatchProcessing() {
        Order order1 = new Order(CustomerType.REGULAR, "");
        order1.addItem(new Item("Widget", 100.0, 1));

        Order order2 = new Order(CustomerType.VIP, "SAVE10");
        order2.addItem(new Item("Widget", 100.0, 1));

        PricingResult[] results = engine.batchCalculatePrice(new Order[]{order1, order2});

        assertEquals(2, results.length);
        assertEquals(110.0, results[0].getFinalPrice(), 0.01);
        assertEquals(72.75, results[1].getFinalPrice(), 0.01);
    }

    @Test
    public void testSave15DiscountCode() {
        Order order = new Order(CustomerType.REGULAR, "SAVE15");
        order.addItem(new Item("Widget", 100.0, 1));

        PricingResult result = engine.calculatePrice(order);

        assertEquals(100.0, result.getSubtotal(), 0.01);
        assertEquals(15.0, result.getDiscountAmount(), 0.01);
        assertEquals(8.5, result.getTax(), 0.01);
        assertEquals(93.5, result.getFinalPrice(), 0.01);
    }

    @Test
    public void testSave25DiscountCode() {
        Order order = new Order(CustomerType.REGULAR, "SAVE25");
        order.addItem(new Item("Widget", 100.0, 1));

        PricingResult result = engine.calculatePrice(order);

        assertEquals(100.0, result.getSubtotal(), 0.01);
        assertEquals(25.0, result.getDiscountAmount(), 0.01);
        assertEquals(7.5, result.getTax(), 0.01);
        assertEquals(82.5, result.getFinalPrice(), 0.01);
    }
}
