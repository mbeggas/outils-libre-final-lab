package org.example;

import java.util.Arrays;
import java.util.List;

import org.example.enums.CustomerType;
import org.example.enums.DiscountCode;
import org.example.model.PriceResult;
import org.example.service.PricingService;

public class App {

    public static void main(String[] args) {

        PricingService service = new PricingService();

        List<Double> prices = Arrays.asList(100.0, 50.0, 30.0);
        List<Integer> qty = Arrays.asList(1, 2, 3);

        PriceResult result = service.calculate(
                prices,
                qty,
                CustomerType.VIP,
                DiscountCode.SAVE10
        );

        System.out.println("Subtotal: " + result.getSubtotal());
        System.out.println("Discount: " + result.getDiscount());
        System.out.println("Tax: " + result.getTax());
        System.out.println("Final Price: " + result.getFinalPrice());
    }
}