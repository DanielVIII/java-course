package service;

import model.Dish;
import model.Order;
import model.Waiter;
import util.AppLogger;

import java.time.LocalDateTime;
import java.util.List;
import java.util.logging.Logger;

public class WaiterService {
    private static final Logger LOGGER = AppLogger.getLogger(WaiterService.class);

    public void createOrder(List<Order> orders, int table, Dish dish, Waiter waiter) {
        Order order = new Order(table, dish, waiter, LocalDateTime.now(), Order.Status.NEW);
        orders.add(order);
    }
}