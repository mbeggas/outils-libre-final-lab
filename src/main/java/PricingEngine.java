public class PricingEngine {

    public static double calculateSubtotal(double[] prices, int[] quantities) {
        double subtotal = 0;

        for (int i = 0; i < prices.length; i++) {
            subtotal += prices[i] * quantities[i];
        }

        return subtotal;
    }

    public static double applyDiscount(double subtotal, String discountCode) {
        if (discountCode == null) {
            return subtotal;
        }

        switch (discountCode) {
            case "SAVE10":
                return subtotal * 0.9;
            case "SAVE20":
                return subtotal * 0.8;
            default:
                return subtotal;
        }
    }
}
