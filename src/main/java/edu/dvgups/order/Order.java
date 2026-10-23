package edu.dvgups.order;

public abstract class Order {

    private final String id;
    private final double basePrice;
    private final int quantity;

    protected Order(String id, double basePrice, int quantity) {
        if (basePrice < 0 || quantity <= 0) {
            throw new IllegalArgumentException("basePrice >= 0 and quantity > 0 required");
        }
        this.id = id;
        this.basePrice = basePrice;
        this.quantity = quantity;
    }

    public String getId() {
        return id;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public abstract double total();

    @Override
    public String toString() {
        return String.format(
                "%s[Номер=%s, База=%.2f, Кол-во=%d, Итого=%.2f]",
                getClass().getSimpleName(),
                id,
                basePrice,
                quantity,
                total()
        );
    }
}