import java.util.Arrays;

import org.example.PricingEngine;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class PricingEngineTest {

    @Test
    void testPricingCalculation() {

        PricingEngine engine = new PricingEngine();

        double result = engine.calculate(
                Arrays.asList(10.0, 20.0, 30.0),
                Arrays.asList(1, 2, 1),
                "VIP",
                "SAVE10"
        );

        assertTrue(result > 0);
    }
}