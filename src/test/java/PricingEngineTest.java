import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PricingEngineTest {
    @Test
    void vipCustomerGetsTwentyPercentDiscount() {
        Item book = new Item("Book", 100.0);
        PricingRequest request = new PricingRequest(List.of(book), "VIP");
        PricingEngine engine = new PricingEngine();

        Invoice invoice = engine.calculateInvoice(request);

        assertEquals(100.0, invoice.getSubtotal());
        assertEquals(20.0, invoice.getDiscount());
        assertEquals(80.0, invoice.getTotal());
    }

    @Test
    void regularCustomerPaysFullPrice() {
        Item book = new Item("Book", 100.0);
        PricingRequest request = new PricingRequest(List.of(book), "REGULAR");
        PricingEngine engine = new PricingEngine();

        Invoice invoice = engine.calculateInvoice(request);

        assertEquals(100.0, invoice.getSubtotal());
        assertEquals(0.0, invoice.getDiscount());
        assertEquals(100.0, invoice.getTotal());
    }

    @Test
    void multipleItemsCalculateCorrectTotal() {
        Item book = new Item("Book", 50.0);
        Item pen = new Item("Pen", 10.0);
        PricingRequest request = new PricingRequest(List.of(book, pen), "VIP");
        PricingEngine engine = new PricingEngine();

        Invoice invoice = engine.calculateInvoice(request);

        assertEquals(60.0, invoice.getSubtotal());
        assertEquals(12.0, invoice.getDiscount());
        assertEquals(48.0, invoice.getTotal());
    }
}
