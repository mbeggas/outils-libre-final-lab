package com.lab.pricing;

import java.util.ArrayList;
import java.util.List;

public class IntegrationRunner {

    public static void main(String[] args) throws Exception {
        String itemsArg    = null;
        String customerArg = "REGULAR";
        String promoArg    = null;

        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "--items":    itemsArg    = args[++i]; break;
                case "--customer": customerArg = args[++i]; break;
                case "--promo":    promoArg    = args[++i]; break;
            }
        }

        if (itemsArg == null) {
            System.err.println("Usage: --items price:qty[,...] --customer TYPE [--promo CODE]");
            System.exit(1);
        }

        List<OrderItem> items = new ArrayList<>();
        for (String token : itemsArg.split(",")) {
            String[] parts = token.trim().split(":");
            items.add(new OrderItem(Double.parseDouble(parts[0]), Integer.parseInt(parts[1])));
        }

        CustomerType customerType = CustomerType.fromString(customerArg);
        PricingService service    = new PricingService();
        PriceBreakdown bd         = service.calculatePrice(items, customerType, promoArg);

        System.out.printf("RESULT:subtotal=%.4f,discount=%.4f,tax=%.4f,final=%.4f%n",
            bd.getSubtotal(), bd.getDiscountAmount(), bd.getTaxAmount(), bd.getFinalPrice());
    }
}
