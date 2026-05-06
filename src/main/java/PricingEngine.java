public class PricingEngine {

    private final DiscountService discountService = new DiscountService();
    private final TaxService taxService = new TaxService();

    public double calc(double price, int qty, String customerType, String discountCode) {

        // Step 1: subtotal
        double total = price * qty;

        // Step 2: apply customer discount
        total = discountService.applyCustomerDiscount(total, customerType);

        // Step 3: apply discount code
        total = discountService.applyCodeDiscount(total, discountCode);

        // Step 4: apply tax
        total = taxService.applyTax(total);

        return total;
    }
}