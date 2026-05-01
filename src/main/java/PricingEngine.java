import java.util.List;

public class PricingEngine {
    public double calculateTotal(List<Item> items, String customerType) {
        double subtotal = computeTotal(items);
        DiscountStrategy strategy = getDiscountStrategy(customerType);
        return strategy.applyDiscount(subtotal);
    }

    private double computeTotal(List<Item> items) {
        return items.stream()
                .mapToDouble(Item::getPrice)
                .sum();
    }

    private DiscountStrategy getDiscountStrategy(String customerType) {
        if ("VIP".equalsIgnoreCase(customerType)) {
            return new VipDiscount();
        }
        return new RegularDiscount();
    }
}
