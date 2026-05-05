package com.lab.pricing;

public class PricingEngineApp {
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
}
