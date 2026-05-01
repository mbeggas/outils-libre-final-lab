public class VipDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double subtotal) {
        return subtotal * (1 - Constants.VIP_DISCOUNT_RATE);
    }
}
