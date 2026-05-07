package pricing;

public class Main {

    public static void main(String[] args) {

        PricingEngine engine = new PricingEngine();

        double[] prices = {100, 50};
        int[] qty = {1, 2};

        double result = engine.calculate(
                prices,
                qty,
                "VIP",
                "SAVE10"
        );

        System.out.println("Final Price = " + result);
    }
}