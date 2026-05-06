package org.example;

public enum DiscountCode {
    NONE,
    SAVE10,
    SAVE20;

    public static DiscountCode from(String code) {
        if (code == null || code.isBlank()) {
            return NONE;
        }

        try {
            return DiscountCode.valueOf(code.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return NONE;
        }
    }

    public DiscountStrategy strategy() {
        return switch (this) {
            case SAVE10 -> new SAVE10Discount();
            case SAVE20 -> new SAVE20Discount();
            default -> amount -> amount;
        };
    }
}
