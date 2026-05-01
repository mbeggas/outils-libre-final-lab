import java.util.List;

public class PricingEngine {
    public double calculateTotal(List<Item> items, String customerType) {
        double subtotal = computeTotal(items);

        if ("VIP".equalsIgnoreCase(customerType)) {
            return subtotal * 0.8;
        }

        return subtotal;
    }

    private double computeTotal(List<Item> items) {
        return items.stream()
                .mapToDouble(Item::getPrice)
                .sum();
    }
}
