import java.util.List;

public class PricingEngine {
    public double calculateTotal(PricingRequest request) {
        double subtotal = computeTotal(request.getItems());
        DiscountStrategy strategy = DiscountFactory.getStrategy(request.getCustomerType());
        return strategy.applyDiscount(subtotal);
    }

    private double computeTotal(List<Item> items) {
        return items.stream()
                .mapToDouble(Item::getPrice)
                .sum();
    }
}
