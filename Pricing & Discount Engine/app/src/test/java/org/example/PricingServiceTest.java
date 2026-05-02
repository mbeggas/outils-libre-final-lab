package org.example;

import java.util.Arrays;
import java.util.List;

import org.example.enums.CustomerType;
import org.example.enums.DiscountCode;
import org.example.model.PriceResult;
import org.example.service.PricingService;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class PricingServiceTest {

    PricingService service = new PricingService();

    @Test
    void testRegularNoDiscount() {
        List<Double> prices = Arrays.asList(100.0);
        List<Integer> qty = Arrays.asList(1);

        PriceResult result = service.calculate(
                prices, qty,
                CustomerType.REGULAR,
                null
        );

        assertEquals(100.0, result.getSubtotal(), 0.01);
        assertEquals(0.0, result.getDiscount(), 0.01);
        assertEquals(15.0, result.getTax(), 0.01);
        assertEquals(115.0, result.getFinalPrice(), 0.01);
    }

    @Test
    void testSave10Discount() {
        List<Double> prices = Arrays.asList(100.0);
        List<Integer> qty = Arrays.asList(1);

        PriceResult result = service.calculate(
                prices, qty,
                CustomerType.REGULAR,
                DiscountCode.SAVE10
        );

        assertEquals(100.0, result.getSubtotal(), 0.01);
        assertEquals(10.0, result.getDiscount(), 0.01);
        assertEquals(13.5, result.getTax(), 0.01);
        assertEquals(103.5, result.getFinalPrice(), 0.01);
    }

    @Test
    void testSave20Discount() {
        List<Double> prices = Arrays.asList(200.0);
        List<Integer> qty = Arrays.asList(1);

        PriceResult result = service.calculate(
                prices, qty,
                CustomerType.REGULAR,
                DiscountCode.SAVE20
        );

        assertEquals(200.0, result.getSubtotal(), 0.01);
        assertEquals(40.0, result.getDiscount(), 0.01);
        assertEquals(24.0, result.getTax(), 0.01);
        assertEquals(184.0, result.getFinalPrice(), 0.01);
    }

    @Test
    void testVipCustomerDiscount() {
        List<Double> prices = Arrays.asList(200.0);
        List<Integer> qty = Arrays.asList(1); 

        

        PriceResult result = service.calculate(
                prices, qty,
                CustomerType.VIP,
                null
        );

        assertEquals(200.0, result.getSubtotal(), 0.01);
        assertEquals(50.0, result.getDiscount(), 0.01);
        assertEquals(22.5, result.getTax(), 0.01);
        assertEquals(172.5, result.getFinalPrice(), 0.01);
    }

    @Test
    void testVipDiscountCode() {
        List<Double> prices = Arrays.asList(100.0);
        List<Integer> qty = Arrays.asList(1);

        PriceResult result = service.calculate(prices, qty, CustomerType.REGULAR, DiscountCode.VIP);
    
            System.out.println("Subtotal: " + result.getSubtotal());
            System.out.println("Discount: " + result.getDiscount());
            System.out.println("Tax: " + result.getTax());
            System.out.println("Final: " + result.getFinalPrice());

        assertEquals(100.0, result.getSubtotal(), 0.01);
        assertEquals(30.0, result.getDiscount(), 0.01);
        assertEquals(9.0, result.getTax(), 0.01);
        assertEquals(79.0, result.getFinalPrice(), 0.01);
    }

    @Test
    void testMultipleItems() {
        List<Double> prices = Arrays.asList(100.0, 50.0);
        List<Integer> qty = Arrays.asList(1, 2);

        PriceResult result = service.calculate(
                prices, qty,
                CustomerType.REGULAR,
                DiscountCode.SAVE10
        );

        assertEquals(200.0, result.getSubtotal(), 0.01);
        assertEquals(20.0, result.getDiscount(), 0.01);
        assertEquals(27.0, result.getTax(), 0.01);
        assertEquals(207.0, result.getFinalPrice(), 0.01);
    }
}