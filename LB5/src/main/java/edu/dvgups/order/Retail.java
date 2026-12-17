package edu.dvgups.order;

public class Retail extends Order implements Payable, Shippable {
    private static final long SHIPPING = 300L;

    public Retail(String id, long basePrice, int quantity) {
        super(id, basePrice, quantity);
    }

    @Override
    public long total() {
        long baseSum = getBasePrice() * getQuantity();
        long vat = baseSum * 20 / 100; // 20% НДС
        return baseSum + vat + SHIPPING;
    }

    @Override
    public long amountToPay() { return total(); }

    @Override
    public long shippingCost() { return SHIPPING; }

    @Override
    public int deliveryDays() { return 3; }
}