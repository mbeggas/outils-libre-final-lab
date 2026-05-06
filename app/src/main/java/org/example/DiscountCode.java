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
            case SAVE10 -> amount -> amount * 0.9;
            case SAVE20 -> amount -> amount * 0.8;
            default -> amount -> amount;
        };
    }
}
