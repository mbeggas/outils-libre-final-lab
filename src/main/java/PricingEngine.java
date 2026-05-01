import java.util.List;

public class PricingEngine {
    public Invoice calculateInvoice(PricingRequest request) {
        double subtotal = computeTotal(request.getItems());
        DiscountStrategy strategy = DiscountFactory.getStrategy(request.getCustomerType());
        double total = strategy.applyDiscount(subtotal);
        double discount = subtotal - total;

        return new Invoice(request.getItems(), request.getCustomerType(), subtotal, discount, total);
    }

    private double computeTotal(List<Item> items) {
        return items.stream()
                .mapToDouble(Item::getPrice)
                .sum();
    }
}
