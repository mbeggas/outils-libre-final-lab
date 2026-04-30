public class DiscountService {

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

    public static double applyVIPDiscount(double amount, String customerType) {
        if ("VIP".equals(customerType)) {
            return amount * 0.95;
        }
        return amount;
    }
}
