import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PricingEngineTest {

    PricingEngine engine = new PricingEngine();

    @Test
    public void testRegularCustomerNoDiscount() {
        double result = engine.calc(100, 1, "REGULAR", "");

        // 100 + 19% tax = 119
        assertEquals(119.0, result, 0.01);
    }

    @Test
    public void testVipCustomer() {
        double result = engine.calc(100, 1, "VIP", "");

        // VIP discount 20% then tax
        // 100 * 0.8 = 80 → +19% = 95.2
        assertEquals(95.2, result, 0.01);
    }

    @Test
    public void testSave10Discount() {
        double result = engine.calc(100, 1, "REGULAR", "SAVE10");

        // 100 - 10 = 90 → +19% = 107.1
        assertEquals(107.1, result, 0.01);
    }
}