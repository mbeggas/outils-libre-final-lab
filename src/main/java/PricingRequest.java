import java.util.List;

public class PricingRequest {
    private final List<Item> items;
    private final String customerType;

    public PricingRequest(List<Item> items, String customerType) {
        this.items = items;
        this.customerType = customerType;
    }

    public List<Item> getItems() {
        return items;
    }

    public String getCustomerType() {
        return customerType;
    }
}
