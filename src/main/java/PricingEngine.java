import java.util.List;

public class PricingEngine {
    public double calculateTotal(List<Item> items, String customerType) {
        double subtotal = items.stream()
                .mapToDouble(Item::getPrice)
                .sum();

        if ("VIP".equalsIgnoreCase(customerType)) {
            return subtotal * 0.8;
        }

        return subtotal;
    }
}
