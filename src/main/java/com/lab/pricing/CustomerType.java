package com.lab.pricing;

public enum CustomerType {
    REGULAR,
    VIP;

    public static CustomerType fromString(String value) {
        if (value == null) return REGULAR;
        try {
            return valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Unknown customer type: " + value);
        }
    }
}
