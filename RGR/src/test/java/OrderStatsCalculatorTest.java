import model.Dish;
import model.Order;
import model.Waiter;
import org.junit.jupiter.api.Test;
import service.OrderStatsCalculator;
import service.WaiterService;
import service.WaiterWorker;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OrderStatsCalculatorTest {

    private final OrderStatsCalculator calc = new OrderStatsCalculator();

    @Test
    void testActiveOrdersByTable() {
        Dish dish = new Dish("Паста", 50000L);
        Waiter waiter = new Waiter("Иван", 1);

        List<Order> orders = List.of(
                new Order(1, dish, waiter, LocalDateTime.now(), Order.Status.NEW),
                new Order(1, dish, waiter, LocalDateTime.now(), Order.Status.COMPLETED),
                new Order(2, dish, waiter, LocalDateTime.now(), Order.Status.COOKING)
        );
        Map<Integer, List<Order>> result = calc.activeOrdersByTable(orders);

        assertEquals(2, result.size());
        assertEquals(1, result.get(1).size());
        assertEquals(1, result.get(2).size());
    }

    @Test
    void testRevenueByWaiter() {
        Waiter waiter1 = new Waiter("Иван", 1);
        Waiter waiter2 = new Waiter("Петр", 2);

        Dish pasta = new Dish("Паста", 50000L);
        Dish steak = new Dish("Стейк", 150000L);

        List<Order> orders = List.of(
                new Order(1, pasta, waiter1, LocalDateTime.now(), Order.Status.COMPLETED),
                new Order(2, pasta, waiter1, LocalDateTime.now(), Order.Status.COMPLETED),
                new Order(3, steak, waiter2, LocalDateTime.now(), Order.Status.COMPLETED)
        );

        Map<String, Long> rev = calc.revenueByWaiter(orders);

        assertEquals(100000L, rev.get("Иван"));
        assertEquals(150000L, rev.get("Петр"));
    }

    @Test
    void testAverageCompletionTime() {
        Dish dish = new Dish("Суп", 25000L);
        Waiter waiter = new Waiter("Анна", 3);

        List<Order> orders = List.of(
                new Order(1, dish, waiter, LocalDateTime.now(), Order.Status.COMPLETED),
                new Order(2, dish, waiter, LocalDateTime.now(), Order.Status.NEW)
        );

        assertEquals(15.0, calc.averageCompletionTime(orders), 0.01);
    }

    @Test
    void testMultithreadingOrdersAreNotLost() throws InterruptedException {
        List<Order> sharedOrders = Collections.synchronizedList(new ArrayList<>());
        WaiterService waiterService = new WaiterService();

        int waitersCount = 5;
        int ordersPerWaiter = 100;
        ExecutorService executor = Executors.newFixedThreadPool(waitersCount);

        for (int i = 1; i <= waitersCount; i++) {
            Waiter waiter = new Waiter("Официант " + i, i);
            executor.execute(new WaiterWorker(waiter, waiterService, sharedOrders, ordersPerWaiter));
        }

        executor.shutdown();
        assertTrue(executor.awaitTermination(10, TimeUnit.SECONDS), "Потоки не успели завершиться");

        assertEquals(waitersCount * ordersPerWaiter, sharedOrders.size(), "Некоторые заказы были потеряны");
    }
}