package com.pricing;

import com.pricing.service.TaxService;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Unit tests for TaxService.
 */
public class TaxServiceTest {
    private TaxService taxService;

    @Before
    public void setUp() {
        taxService = new TaxService();
    }

    @Test
    public void testRegularCustomerTax() {
        double tax = taxService.calculateTax(100.0, false);
        assertEquals(10.0, tax, 0.01);  // 10% tax
    }

    @Test
    public void testVIPCustomerTax() {
        double tax = taxService.calculateTax(100.0, true);
        assertEquals(5.0, tax, 0.01);  // 5% tax for VIP
    }

    @Test
    public void testRegularTaxRate() {
        double rate = taxService.getTaxRate(false);
        assertEquals(0.10, rate, 0.01);
    }

    @Test
    public void testVIPTaxRate() {
        double rate = taxService.getTaxRate(true);
        assertEquals(0.05, rate, 0.01);
    }

    @Test
    public void testZeroAmountTax() {
        double tax = taxService.calculateTax(0.0, false);
        assertEquals(0.0, tax, 0.01);
    }

    @Test
    public void testLargeAmountTax() {
        double tax = taxService.calculateTax(1000.0, false);
        assertEquals(100.0, tax, 0.01);
    }
}
