package com.pricing;

import com.pricing.model.Item;
import com.pricing.model.Order;
import com.pricing.model.CustomerType;
import com.pricing.service.OrderValidator;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Unit tests for OrderValidator service.
 */
public class OrderValidatorTest {
    private OrderValidator validator;

    @Before
    public void setUp() {
        validator = new OrderValidator();
    }

    @Test
    public void testValidOrderWithSingleItem() {
        Order order = new Order(CustomerType.REGULAR, "");
        order.addItem(new Item("Widget", 50.0, 1));

        assertTrue(validator.isValid(order));
    }

    @Test
    public void testValidOrderWithMultipleItems() {
        Order order = new Order(CustomerType.REGULAR, "");
        order.addItem(new Item("Widget", 50.0, 1));
        order.addItem(new Item("Gadget", 30.0, 2));

        assertTrue(validator.isValid(order));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNullOrderThrows() {
        validator.validateOrder(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEmptyOrderThrows() {
        Order order = new Order(CustomerType.REGULAR, "");
        validator.validateOrder(order);
    }

    @Test
    public void testIsValidReturnsFalseForEmptyOrder() {
        Order order = new Order(CustomerType.REGULAR, "");
        assertFalse(validator.isValid(order));
    }

    @Test
    public void testOrderWithLargeValue() {
        Order order = new Order(CustomerType.REGULAR, "");
        order.addItem(new Item("Widget", 999999.0, 1));

        assertTrue(validator.isValid(order));
    }
}
