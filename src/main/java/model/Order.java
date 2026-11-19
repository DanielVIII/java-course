package model;

import java.time.LocalDateTime;

public class Order {

    private int table;
    private String dish;
    private String waiter;
    private LocalDateTime timestamp;
    private String status;

    public Order(int table, String dish, String waiter, LocalDateTime timestamp, String status) {
        this.table = table;
        this.dish = dish;
        this.waiter = waiter;
        this.timestamp = timestamp;
        this.status = status;
    }

    public int getTable() {
        return table;
    }

    public String getDish() {
        return dish;
    }

    public String getWaiter() {
        return waiter;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "Заказ (стол: " + table + ", блюдо: " + dish + ", официант: " + waiter + ", время: " + timestamp + ", статус: " + status + ")";
    }
}