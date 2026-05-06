package com.example;

import java.util.List;

public class Order {
    private List<Double> prices;
    private List<Integer> quantities;

    public Order(List<Double> prices, List<Integer> quantities) {
        this.prices = prices;
        this.quantities = quantities;
    }

    public List<Double> getPrices() {
        return prices;
    }

    public List<Integer> getQuantities() {
        return quantities;
    }
}