package com.lab.pricing;

public class PricingEngine {
    private final DiscountCalculator discountCalculator = new DiscountCalculator();
    private final TaxCalculator taxCalculator = new TaxCalculator();

    public PriceResult calculate(double[] itemPrices, int[] quantities, String customerType, String discountCode) {
        if (itemPrices == null || quantities == null) {
            throw new IllegalArgumentException("Item prices and quantities are required");
        }

        if (itemPrices.length != quantities.length) {
            throw new IllegalArgumentException("Item prices and quantities must have the same length");
        }

        double subtotal = 0.0;
        for (int i = 0; i < itemPrices.length; i++) {
            if (itemPrices[i] < 0) {
                throw new IllegalArgumentException("Item prices cannot be negative");
            }
            if (quantities[i] < 0) {
                throw new IllegalArgumentException("Quantities cannot be negative");
            }
            subtotal = subtotal + (itemPrices[i] * quantities[i]);
        }

        CustomerType type = CustomerType.from(customerType);
        double discountAmount = discountCalculator.calculateDiscount(subtotal, type, discountCode);

        double taxableAmount = subtotal - discountAmount;
        double tax = taxCalculator.calculateTax(taxableAmount);
        double finalPrice = taxableAmount + tax;

        return new PriceResult(
                roundToMoney(subtotal),
                roundToMoney(discountAmount),
                roundToMoney(tax),
                roundToMoney(finalPrice)
        );
    }

    public static void main(String[] args) {
        if (args.length != 4) {
            System.err.println("Usage: <prices> <quantities> <customerType> <discountCode>");
            System.err.println("Example: 100.00,50.00 2,1 VIP SAVE10");
            System.exit(1);
        }

        double[] itemPrices = parsePrices(args[0]);
        int[] quantities = parseQuantities(args[1]);
        PriceResult result = new PricingEngine().calculate(itemPrices, quantities, args[2], args[3]);
        System.out.println(result.toJson());
    }

    private static double[] parsePrices(String rawPrices) {
        String[] pieces = rawPrices.split(",");
        double[] itemPrices = new double[pieces.length];
        for (int i = 0; i < pieces.length; i++) {
            itemPrices[i] = Double.parseDouble(pieces[i]);
        }
        return itemPrices;
    }

    private static int[] parseQuantities(String rawQuantities) {
        String[] pieces = rawQuantities.split(",");
        int[] quantities = new int[pieces.length];
        for (int i = 0; i < pieces.length; i++) {
            quantities[i] = Integer.parseInt(pieces[i]);
        }
        return quantities;
    }

    private static double roundToMoney(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
