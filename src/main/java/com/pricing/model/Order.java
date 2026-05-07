package com.pricing.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer order with items and discount code.
 */
public class Order {
    private List<Item> items;
    private CustomerType customerType;
    private String discountCode;

    public Order(CustomerType customerType, String discountCode) {
        this.items = new ArrayList<>();
        this.customerType = customerType;
        this.discountCode = discountCode;
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public List<Item> getItems() {
        return items;
    }

    public CustomerType getCustomerType() {
        return customerType;
    }

    public String getDiscountCode() {
        return discountCode;
    }

    public double getSubtotal() {
        return items.stream()
                .mapToDouble(Item::getSubtotal)
                .sum();
    }
}
