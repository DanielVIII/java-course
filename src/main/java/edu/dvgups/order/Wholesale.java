package edu.dvgups.order;

public class Wholesale extends Order implements Payable, Shippable {
    private static final int BULK_THRESHOLD = 100;

    public Wholesale(String id, long basePrice, int quantity) {
        super(id, basePrice, quantity);
    }

    @Override
    public long total() {
        long sum = getBasePrice() * getQuantity();
        if (getQuantity() >= BULK_THRESHOLD) {
            sum = sum * 90 / 100; // Скидка 10%
        }
        return sum;
    }

    @Override
    public long amountToPay() { return total(); }

    @Override
    public long shippingCost() { return 0L; }

    @Override
    public int deliveryDays() { return 7; }
}