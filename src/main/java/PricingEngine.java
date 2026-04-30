public class PricingEngine {

    // حساب المجموع الأولي
    public static double calculateSubtotal(double[] prices, int[] quantities) {
        double subtotal = 0;

        for (int i = 0; i < prices.length; i++) {
            subtotal += prices[i] * quantities[i];
        }

        return subtotal;
    }

    // تطبيق كود الخصم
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

    // خصم إضافي للـ VIP
    public static double applyVIPDiscount(double amount, String customerType) {
        if ("VIP".equals(customerType)) {
            return amount * 0.95; // خصم 5%
        }
        return amount;
    }

    // إضافة الضريبة
    public static double applyTax(double amount) {
        return amount * 1.15; // ضريبة 15%
    }
}