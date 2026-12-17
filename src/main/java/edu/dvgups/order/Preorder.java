package edu.dvgups.order;

public class Preorder extends Order implements Payable, Shippable {
    private static final long SHIPPING = 500L;

    public Preorder(String id, long basePrice, int quantity) {
        super(id, basePrice, quantity);
    }

    @Override
    public long total() {
        return (getBasePrice() * getQuantity()) + SHIPPING;
    }

    @Override
    public long amountToPay() {
        return total() * 30 / 100; // Предоплата 30%
    }

    @Override
    public long shippingCost() { return SHIPPING; }

    @Override
    public int deliveryDays() { return 14; }
}