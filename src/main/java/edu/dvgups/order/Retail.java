package edu.dvgups.order;

public class Retail extends Order implements Payable, Shippable {

    private static final double VAT = 0.20;
    private static final double SHIPPING = 300.0;

    public Retail(String id, double basePrice, int quantity) {
        super(id, basePrice, quantity);
    }

    @Override
    public double total() {
        return getBasePrice() * getQuantity() * (1 + VAT) + SHIPPING;
    }

    @Override
    public double amountToPay() {
        return total();
    }

    @Override
    public double shippingCost() {
        return SHIPPING;
    }

    @Override
    public int deliveryDays() {
        return 3;
    }
}