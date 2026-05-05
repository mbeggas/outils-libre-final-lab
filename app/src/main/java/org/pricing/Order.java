package org.pricing;

public class Order {

    private final double[] prices;
    private final int[] quantities;
    private final CustomerType customerType;
    private final String discountCode;

    public Order(double[] prices,
                 int[] quantities,
                 CustomerType customerType,
                 String discountCode) {

        this.prices = prices;
        this.quantities = quantities;
        this.customerType = customerType;
        this.discountCode = discountCode;
    }

    public double[] getPrices() {
        return prices;
    }

    public int[] getQuantities() {
        return quantities;
    }

    public CustomerType getCustomerType() {
        return customerType;
    }

    public String getDiscountCode() {
        return discountCode;
    }
}