package com.lab.pricing;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

@DisplayName("TaxCalculator")
class TaxCalculatorTest {

    @Test
    @DisplayName("default rate is 8.5%")
    void defaultRateIs8point5Percent() {
        TaxCalculator calc = new TaxCalculator();
        assertThat(calc.getTaxRate()).isEqualTo(0.085);
    }

    @Test
    @DisplayName("tax on 100.00 at default rate = 8.50")
    void taxOnHundredAtDefaultRate() {
        TaxCalculator calc = new TaxCalculator();
        assertThat(calc.calculate(100.00)).isEqualTo(8.50, within(0.001));
    }

    @Test
    @DisplayName("negative taxable amount throws")
    void negativeAmountThrows() {
        TaxCalculator calc = new TaxCalculator();
        assertThatIllegalArgumentException()
            .isThrownBy(() -> calc.calculate(-1.0));
    }

    @Test
    @DisplayName("tax rate above 1 throws")
    void rateAboveOneThrows() {
        assertThatIllegalArgumentException()
            .isThrownBy(() -> new TaxCalculator(1.5));
    }
}
