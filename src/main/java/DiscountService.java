public class DiscountService {

    public double applyCustomerDiscount(double total, String customerType) {

        if (customerType.equals("VIP")) {
            return total * 0.8;
        }

        return total;
    }

    public double applyCodeDiscount(double total, String code) {

        if (code.equals("SAVE10")) {
            return total - 10;
        }

        if (code.equals("SAVE20")) {
            return total - 20;
        }

        return total;
    }
}