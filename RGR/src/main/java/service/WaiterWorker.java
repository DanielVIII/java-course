package service;

import model.Dish;
import model.Waiter;

import java.util.List;

public class WaiterWorker implements Runnable {
    private final Waiter waiter;
    private final WaiterService waiterService;
    private final List<model.Order> sharedOrders;
    private final int ordersToCreate;

    public WaiterWorker(Waiter waiter, WaiterService waiterService, List<model.Order> sharedOrders, int ordersToCreate) {
        this.waiter = waiter;
        this.waiterService = waiterService;
        this.sharedOrders = sharedOrders;
        this.ordersToCreate = ordersToCreate;
    }

    @Override
    public void run() {
        for (int i = 1; i <= ordersToCreate; i++) {
            Dish dish = new Dish("Блюдо " + i, 10000L);
            int table = (int) (Math.random() * 10) + 1;
            waiterService.createOrder(sharedOrders, table, dish, waiter);
        }
    }
}