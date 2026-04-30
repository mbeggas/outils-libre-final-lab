import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PricingEngineTest {

    @Test
    public void testSubtotal() {
        double[] prices = {10, 20};
        int[] quantities = {1, 2};

        double result = PricingEngine.calculateSubtotal(prices, quantities);

        assertEquals(50, result);
    }

    @Test
    public void testDiscountSAVE10() {
        double result = PricingEngine.applyDiscount(100, "SAVE10");
        assertEquals(90, result);
    }

    @Test
    public void testDiscountSAVE20() {
        double result = PricingEngine.applyDiscount(100, "SAVE20");
        assertEquals(80, result);
    }
    @Test
    public void testVIPDiscount() {
        double result = PricingEngine.applyVIPDiscount(100, "VIP");
        assertEquals(95, result);
    }

    @Test
    public void testTax() {
        double result = PricingEngine.applyTax(100);
        assertEquals(115, result ,0.001);
    }
}
