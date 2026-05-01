import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PricingEngineTest {
    @Test
    void vipCustomerGetsTwentyPercentDiscount() {
        Item book = new Item("Book", 100.0);
        PricingEngine engine = new PricingEngine();

        double total = engine.calculateTotal(List.of(book), "VIP");

        assertEquals(80.0, total);
    }

    @Test
    void regularCustomerPaysFullPrice() {
        Item book = new Item("Book", 100.0);
        PricingEngine engine = new PricingEngine();

        double total = engine.calculateTotal(List.of(book), "REGULAR");

        assertEquals(100.0, total);
    }

    @Test
    void multipleItemsCalculateCorrectTotal() {
        Item book = new Item("Book", 50.0);
        Item pen = new Item("Pen", 10.0);
        PricingEngine engine = new PricingEngine();

        double total = engine.calculateTotal(List.of(book, pen), "VIP");

        assertEquals(48.0, total);
    }
}
