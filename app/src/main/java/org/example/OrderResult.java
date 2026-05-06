package org.example;

public record OrderResult(double subtotal, double discountAmount, double taxAmount, double total) {
}
