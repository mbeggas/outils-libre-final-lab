package com.lab.pricing;

public enum CustomerType {
    REGULAR,
    VIP;

    public static CustomerType from(String value) {
        if (value != null && value.equalsIgnoreCase("VIP")) {
            return VIP;
        }
        return REGULAR;
    }
}
