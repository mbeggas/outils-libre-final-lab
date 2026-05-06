package org.example;

public enum CustomerType {
    REGULAR,
    VIP;

    public static CustomerType from(String value) {
        if (value == null || value.isBlank()) {
            return REGULAR;
        }

        try {
            return CustomerType.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return REGULAR;
        }
    }

    public DiscountStrategy discountStrategy() {
        return switch (this) {
            case VIP -> amount -> amount * 0.8;
            default -> amount -> amount;
        };
    }
}
