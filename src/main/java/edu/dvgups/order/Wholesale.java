package edu.dvgups.order;

public class Wholesale extends Order implements Payable, Shippable {

    private static final double BULK_DISCOUNT = 0.10;
    private static final int BULK_THRESHOLD = 100;

    public Wholesale(String id, double basePrice, int quantity) {
        super(id, basePrice, quantity);
    }

    @Override
    public double total() {
        double sum = getBasePrice() * getQuantity();
        if (getQuantity() >= BULK_THRESHOLD) {
            sum *= (1 - BULK_DISCOUNT);
        }
        return sum;
    }

    @Override
    public double amountToPay() {
        return total();
    }

    @Override
    public double shippingCost() {
        return 0.0;
    }

    @Override
    public int deliveryDays() {
        return 7;
    }
}