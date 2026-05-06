package org.example;

@FunctionalInterface
public interface DiscountStrategy {
    double apply(double amount);
}