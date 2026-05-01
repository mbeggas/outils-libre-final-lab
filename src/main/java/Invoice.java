import java.util.List;

public class Invoice {
    private final List<Item> items;
    private final String customerType;
    private final double subtotal;
    private final double discount;
    private final double total;

    public Invoice(List<Item> items, String customerType, double subtotal, double discount, double total) {
        this.items = items;
        this.customerType = customerType;
        this.subtotal = subtotal;
        this.discount = discount;
        this.total = total;
    }

    public List<Item> getItems() {
        return items;
    }

    public String getCustomerType() {
        return customerType;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getDiscount() {
        return discount;
    }

    public double getTotal() {
        return total;
    }
}
