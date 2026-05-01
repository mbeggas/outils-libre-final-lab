public class InvoicePrinter {
    public void print(Invoice invoice) {
        System.out.println("=== Invoice ===");
        System.out.println("Customer Type: " + invoice.getCustomerType());
        System.out.println("Items:");
        invoice.getItems().forEach(item ->
            System.out.println("  - " + item.getName() + ": $" + item.getPrice()));
        System.out.println("Subtotal: $" + invoice.getSubtotal());
        System.out.println("Discount: $" + invoice.getDiscount());
        System.out.println("Total: $" + invoice.getTotal());
    }
}
