package com.lab.pricing;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.Collections;
import java.util.List;
import static org.assertj.core.api.Assertions.*;

@DisplayName("PricingService")
class PricingServiceTest {

    private PricingService service;

    @BeforeEach
    void setUp() {
        service = new PricingService();
    }

    @Test
    @DisplayName("single item subtotal correct")
    void singleItemSubtotal() {
        List<OrderItem> items = List.of(new OrderItem(10.00, 3));
        PriceBreakdown bd = service.calculatePrice(items, CustomerType.REGULAR, null);
        assertThat(bd.getSubtotal()).isEqualTo(30.00, within(0.001));
    }

    @Test
    @DisplayName("no promo: tax only")
    void noPricingCode_TaxOnly() {
        List<OrderItem> items = List.of(new OrderItem(100.00, 1));
        PriceBreakdown bd = service.calculatePrice(items, CustomerType.REGULAR, null);
        assertThat(bd.getDiscountAmount()).isEqualTo(0.00, within(0.001));
        assertThat(bd.getTaxAmount()).isEqualTo(8.50, within(0.001));
        assertThat(bd.getFinalPrice()).isEqualTo(108.50, within(0.001));
    }

    @Test
    @DisplayName("SAVE10 on 200 gives correct final price")
    void save10OnTwoHundred() {
        List<OrderItem> items = List.of(new OrderItem(200.00, 1));
        PriceBreakdown bd = service.calculatePrice(items, CustomerType.REGULAR, "SAVE10");
        assertThat(bd.getDiscountAmount()).isEqualTo(20.00, within(0.001));
        assertThat(bd.getFinalPrice()).isEqualTo(195.30, within(0.001));
    }

    @Test
    @DisplayName("VIP + SAVE10 combined discount")
    void vipWithSave10() {
        List<OrderItem> items = List.of(new OrderItem(100.00, 1));
        PriceBreakdown bd = service.calculatePrice(items, CustomerType.VIP, "SAVE10");
        assertThat(bd.getDiscountAmount()).isEqualTo(14.50, within(0.001));
    }

    @Test
    @DisplayName("empty item list throws")
    void emptyItemListThrows() {
        assertThatIllegalArgumentException()
            .isThrownBy(() -> service.calculatePrice(
                Collections.emptyList(), CustomerType.REGULAR, null));
    }
}
