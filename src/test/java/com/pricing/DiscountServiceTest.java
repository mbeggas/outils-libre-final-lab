package com.pricing;

import com.pricing.service.DiscountService;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Unit tests for DiscountService.
 */
public class DiscountServiceTest {
    private DiscountService discountService;

    @Before
    public void setUp() {
        discountService = new DiscountService();
    }

    @Test
    public void testSave10Code() {
        double discount = discountService.calculateDiscount(100.0, "SAVE10");
        assertEquals(10.0, discount, 0.01);
    }

    @Test
    public void testSave15Code() {
        double discount = discountService.calculateDiscount(100.0, "SAVE15");
        assertEquals(15.0, discount, 0.01);
    }

    @Test
    public void testSave20Code() {
        double discount = discountService.calculateDiscount(100.0, "SAVE20");
        assertEquals(20.0, discount, 0.01);
    }

    @Test
    public void testSave25Code() {
        double discount = discountService.calculateDiscount(100.0, "SAVE25");
        assertEquals(25.0, discount, 0.01);
    }

    @Test
    public void testInvalidCode() {
        double discount = discountService.calculateDiscount(100.0, "INVALID");
        assertEquals(0.0, discount, 0.01);
    }

    @Test
    public void testNullCode() {
        double discount = discountService.calculateDiscount(100.0, null);
        assertEquals(0.0, discount, 0.01);
    }

    @Test
    public void testEmptyCode() {
        double discount = discountService.calculateDiscount(100.0, "");
        assertEquals(0.0, discount, 0.01);
    }

    @Test
    public void testIsValidCodeSave10() {
        assertTrue(discountService.isValidCode("SAVE10"));
    }

    @Test
    public void testIsValidCodeInvalid() {
        assertFalse(discountService.isValidCode("INVALID"));
    }

    @Test
    public void testIsValidCodeNull() {
        assertFalse(discountService.isValidCode(null));
    }

    @Test
    public void testTotalDiscountWithCodeOnly() {
        double discount = discountService.calculateTotalDiscount(100.0, "SAVE20", 1.0);
        assertEquals(20.0, discount, 0.01);
    }

    @Test
    public void testTotalDiscountWithVIPOnly() {
        // 15% VIP discount on $100
        double discount = discountService.calculateTotalDiscount(100.0, "", 0.85);
        assertEquals(15.0, discount, 0.01);
    }

    @Test
    public void testTotalDiscountWithCodeAndVIP() {
        // 20% code discount + 15% VIP on remaining = 35% total
        double discount = discountService.calculateTotalDiscount(100.0, "SAVE20", 0.85);
        assertEquals(35.0, discount, 0.01);
    }
}
