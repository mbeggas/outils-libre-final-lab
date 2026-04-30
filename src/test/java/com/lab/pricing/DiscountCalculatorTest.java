package com.lab.pricing;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

@DisplayName("DiscountCalculator")
class DiscountCalculatorTest {

    private DiscountCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new DiscountCalculator();
    }

    @Test
    @DisplayName("SAVE10 applies 10% discount")
    void save10Applies10Percent() {
        double discount = calculator.calculate(100.0, "SAVE10", CustomerType.REGULAR);
        assertThat(discount).isEqualTo(10.0, within(0.001));
    }

    @Test
    @DisplayName("SAVE20 applies 20% discount")
    void save20Applies20Percent() {
        double discount = calculator.calculate(100.0, "SAVE20", CustomerType.REGULAR);
        assertThat(discount).isEqualTo(20.0, within(0.001));
    }

    @Test
    @DisplayName("null promo code means no discount")
    void nullPromoMeansNoDiscount() {
        double discount = calculator.calculate(100.0, null, CustomerType.REGULAR);
        assertThat(discount).isEqualTo(0.0);
    }

    @Test
    @DisplayName("VIP gets 5% loyalty discount")
    void vipGetsLoyaltyDiscount() {
        double discount = calculator.calculate(100.0, null, CustomerType.VIP);
        assertThat(discount).isEqualTo(5.0, within(0.001));
    }

    @Test
    @DisplayName("unknown promo code throws")
    void unknownPromoCodeThrows() {
        assertThatIllegalArgumentException()
            .isThrownBy(() -> calculator.calculate(100.0, "FAKE99", CustomerType.REGULAR));
    }
}
