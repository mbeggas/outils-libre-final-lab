public class PricingEngine {

    private final DiscountService discountService = new DiscountService();
    private final TaxService taxService = new TaxService();

    public double calc(double price, int qty, CustomerType customerType, String discountCode) {

        double total = price * qty;

        total = discountService.applyCustomerDiscount(total, customerType);

        total = discountService.applyCodeDiscount(total, discountCode);

        total = taxService.applyTax(total);

        return total;
    }
}