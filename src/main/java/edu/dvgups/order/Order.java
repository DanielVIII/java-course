package edu.dvgups.order;

public abstract class Order {
    private final String id;
    private final long basePrice; // long
    private final int quantity;

    protected Order(String id, long basePrice, int quantity) {
        if (basePrice < 0 || quantity <= 0) {
            throw new IllegalArgumentException("basePrice >= 0 and quantity > 0 required");
        }
        this.id = id;
        this.basePrice = basePrice;
        this.quantity = quantity;
    }

    public String getId() { return id; }
    public long getBasePrice() { return basePrice; } // long
    public int getQuantity() { return quantity; }

    public abstract long total(); // long

    @Override
    public String toString() {
        // Обрати внимание: %d для целых чисел
        return String.format("%s[Номер=%s, База=%d, Кол-во=%d, Итого=%d]",
                getClass().getSimpleName(), id, basePrice, quantity, total());
    }
}