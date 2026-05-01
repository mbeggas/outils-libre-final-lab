import java.util.List;

public class PricingApp {
    public static void main(String[] args) {
        Item book = new Item("Book", 19.99);
        Item pen = new Item("Pen", 5.99);
        PricingRequest request = new PricingRequest(List.of(book, pen), "VIP");

        PricingEngine engine = new PricingEngine();
        Invoice invoice = engine.calculateInvoice(request);

        InvoicePrinter printer = new InvoicePrinter();
        printer.print(invoice);
    }
}
