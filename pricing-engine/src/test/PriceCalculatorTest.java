import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PriceCalculatorTest {

    @Test
    void testRegularWithSave10() {
        PriceCalculator calc = new PriceCalculator();

        double result = calc.calculate(
            new double[]{100, 50},
            new int[]{1, 2},
            "REGULAR",
            "SAVE10"
        );

        assertEquals( (100 + 100) * 0.9 * 1.15, result, 0.01);
    }
}