package edu.dvgups.order;

public class Preorder extends Order implements Payable, Shippable {

    private static final double PREPAY_RATE = 0.30;
    private static final double SHIPPING = 500.0;

    public Preorder(String id, double basePrice, int quantity) {
        super(id, basePrice, quantity);
    }

    @Override
    public double total() {
        return getBasePrice() * getQuantity() + SHIPPING;
    }

    @Override
    public double amountToPay() {
        return total() * PREPAY_RATE;
    }

    @Override
    public double shippingCost() {
        return SHIPPING;
    }

    @Override
    public int deliveryDays() {
        return 14;
    }
}