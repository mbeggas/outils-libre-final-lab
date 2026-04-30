package com.lab.pricing;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.assertj.core.api.Assertions.*;

@DisplayName("OrderItem")
class OrderItemTest {

    @Test
    @DisplayName("getLineTotal returns unitPrice x quantity")
    void lineTotalIsProductOfPriceAndQuantity() {
        OrderItem item = new OrderItem(9.99, 3);
        assertThat(item.getLineTotal()).isEqualTo(29.97, within(0.001));
    }

    @Test
    @DisplayName("zero unit price is allowed")
    void zeroPriceIsAllowed() {
        OrderItem item = new OrderItem(0.0, 1);
        assertThat(item.getLineTotal()).isEqualTo(0.0);
    }

    @Test
    @DisplayName("negative unit price throws")
    void negativePriceThrows() {
        assertThatIllegalArgumentException()
            .isThrownBy(() -> new OrderItem(-1.0, 1));
    }

    @Test
    @DisplayName("zero quantity throws")
    void zeroQuantityThrows() {
        assertThatIllegalArgumentException()
            .isThrownBy(() -> new OrderItem(10.0, 0));
    }
}
