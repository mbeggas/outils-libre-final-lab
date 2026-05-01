import java.util.List;

public class PricingEngine {
    public double calculateTotal(List<Item> items, String customerType) {
        double subtotal = computeTotal(items);
        DiscountStrategy strategy = DiscountFactory.getStrategy(customerType);
        return strategy.applyDiscount(subtotal);
    }

    private double computeTotal(List<Item> items) {
        return items.stream()
                .mapToDouble(Item::getPrice)
                .sum();
    }
}
