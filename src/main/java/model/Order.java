package model;

import java.time.LocalDateTime;

public class Order {
    private final int table;
    private final Dish dish;
    private final Waiter waiter;
    private final LocalDateTime timestamp;
    private final Status status;

    // Вложенный enum, чтобы не создавать отдельный файл
    public enum Status {
        NEW,
        COOKING,
        COMPLETED
    }

    public Order(int table, Dish dish, Waiter waiter, LocalDateTime timestamp, Status status) {
        this.table = table;
        this.dish = dish;
        this.waiter = waiter;
        this.timestamp = timestamp;
        this.status = status;
    }

    public int getTable() { return table; }
    public Dish getDish() { return dish; }
    public Waiter getWaiter() { return waiter; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public Status getStatus() { return status; }

    @Override
    public String toString() {
        return "Заказ (стол: " + table + ", блюдо: " + dish.getName() + ", официант: " + waiter.getName() +
                ", время: " + timestamp + ", статус: " + status + ")";
    }
}