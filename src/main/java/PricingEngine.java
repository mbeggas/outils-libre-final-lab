public class PricingEngine {

    public double calc(double price, int qty, String customerType, String discountCode) {

        double total = price * qty;

        if (customerType.equals("VIP")) {
            total = total * 0.8;
        }

        if (discountCode.equals("SAVE10")) {
            total = total - 10;
        }

        if (discountCode.equals("SAVE20")) {
            total = total - 20;
        }

        total = total + (total * 0.19);

        return total;
    }
}