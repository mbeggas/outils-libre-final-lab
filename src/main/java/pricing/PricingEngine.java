package pricing;
public class PricingEngine {

    public double calculate(double[] prices, int[] qty,
                            String customerType,
                            String coupon) {

        double total = 0;

        for (int i = 0; i < prices.length; i++) {
            total += prices[i] * qty[i];
        }

        if (customerType.equals("VIP")) {
            total *= 0.9;
        }

        if (coupon.equals("SAVE10")) {
            total -= 10;
        }

        return total;
    }
}