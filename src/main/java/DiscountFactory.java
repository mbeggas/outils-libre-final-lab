public class DiscountFactory {
    public static DiscountStrategy getStrategy(String customerType) {
        if ("VIP".equalsIgnoreCase(customerType)) {
            return new VipDiscount();
        }
        return new RegularDiscount();
    }
}
