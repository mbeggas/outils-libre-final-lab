/**
 * PricingEngine is responsible for calculating the final price of an order.
 * It applies customer type discounts, discount codes, and tax.
 *
 * This is a legacy implementation (bad design) that will be refactored later.
 */
public class PricingEngine {

    /**
     * Calculates the final price of an order.
     *
     * @param price base price of a single item
     * @param qty number of items
     * @param customerType type of customer (VIP or REGULAR)
     * @param discountCode discount code (SAVE10, SAVE20, etc.)
     * @return final price after applying discounts and tax
     */
    public double calc(double price, int qty, String customerType, String discountCode) {

        // Step 1: Calculate subtotal
        double total = price * qty;

        // Step 2: Apply VIP discount if applicable
        if (customerType.equals("VIP")) {
            total = total * 0.8;
        }

        // Step 3: Apply discount codes
        if (discountCode.equals("SAVE10")) {
            total = total - 10;
        }

        if (discountCode.equals("SAVE20")) {
            total = total - 20;
        }

        // Step 4: Apply tax (19%)
        total = total + (total * 0.19);

        return total;
    }
}