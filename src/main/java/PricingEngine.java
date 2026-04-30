public class PricingEngine {

    public static double calculateSubtotal(double[] prices, int[] quantities) {
        double subtotal = 0;

        for (int i = 0; i < prices.length; i++) {
            subtotal += prices[i] * quantities[i];
        }

        return subtotal;
    }
}