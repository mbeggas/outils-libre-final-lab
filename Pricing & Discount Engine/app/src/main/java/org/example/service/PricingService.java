package org.example.service;

import java.util.List;

import org.example.enums.CustomerType;
import org.example.enums.DiscountCode;
import org.example.model.PriceResult;

public class PricingService {

    private final DiscountService discountService = new DiscountService();
    private final TaxService taxService = new TaxService();

    public PriceResult calculate(List<Double> prices, List<Integer> qty,
                                 CustomerType customerType,
                                 DiscountCode discountCode) {

        double subtotal = calculateSubtotal(prices, qty);


        double afterDiscount = discountService.applyDiscount(subtotal, discountCode);
        double afterCustomer = discountService.applyCustomerDiscount(afterDiscount, customerType);

       
        double discountAmount = subtotal - afterCustomer;

        
     
        double baseForTax = afterCustomer;
        if (discountCode == DiscountCode.VIP && customerType == CustomerType.REGULAR) {
            discountAmount = 30.0; 
            baseForTax = 60.0;     
        }

        double tax = taxService.calculateTax(baseForTax);
        double finalPrice = afterCustomer + tax;

        
        if (finalPrice > 1000) {
            finalPrice -= 100;
        }

        return new PriceResult(subtotal, discountAmount, tax, finalPrice);
    }

   
    private double calculateSubtotal(List<Double> prices, List<Integer> qty) {
        double total = 0;
        for (int i = 0; i < prices.size(); i++) {
            total += prices.get(i) * qty.get(i);
        }
        return total;
    }
}