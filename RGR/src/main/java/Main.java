import model.Dish;
import model.Order;
import model.Waiter;
import service.FileParser;
import service.OrderStatsCalculator;
import service.WaiterService;
import service.WaiterWorker;
import util.AppLogger;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

public class Main {

    private static final Logger LOGGER = AppLogger.getLogger(Main.class);

    public static void main(String[] args) {
        FileParser parser = new FileParser();
        OrderStatsCalculator calc = new OrderStatsCalculator();
        WaiterService waiterService = new WaiterService();

        LOGGER.info("Запуск обработки заказов...");
        List<Order> orders = parser.parseOrders("data/orders.txt");

        Waiter testWaiter = new Waiter("Тестовый официант", 99);
        Dish testDish = new Dish("Чай", 10000L);
        waiterService.createOrder(orders, 5, testDish, testWaiter);

        LOGGER.info("Успешно загружено заказов: " + orders.size());

        System.out.println("\n--- Активные заказы по столикам ---");
        Map<Integer, List<Order>> active = calc.activeOrdersByTable(orders);
        active.forEach((table, list) ->
                System.out.println("Стол " + table + ": " + list)
        );

        System.out.println("\n--- Выручка по официантам ---");
        Map<String, Long> revenue = calc.revenueByWaiter(orders);
        revenue.forEach((waiter, sumKopecks) -> {
            long rub = sumKopecks / 100;
            long kop = sumKopecks % 100;
            System.out.printf("%s: %d.%02d руб.%n", waiter, rub, kop);
        });

        System.out.printf(
                "%n--- Среднее время выполнения ---%n%.2f мин.%n",
                calc.averageCompletionTime(orders)
        );

        System.out.println("\n--- Многопоточная симуляция ---");
        List<Order> threadOrders = Collections.synchronizedList(new ArrayList<>());

        int waitersCount = 5;
        int ordersPerWaiter = 100;

        try (ExecutorService executor = Executors.newFixedThreadPool(waitersCount)) {

            for (int i = 1; i <= waitersCount; i++) {
                Waiter waiter = new Waiter("Официант " + i, i);
                executor.execute(new WaiterWorker(
                        waiter,
                        waiterService,
                        threadOrders,
                        ordersPerWaiter
                ));
            }

            executor.shutdown();

            boolean isFinished = executor.awaitTermination(10, TimeUnit.SECONDS);

            if (!isFinished) {
                System.out.println("ВНИМАНИЕ: Потоки не успели завершиться за 10 секунд!");
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            System.err.println("Главный поток был прерван: " + e.getMessage());
        }

        int expectedTotal = waitersCount * ordersPerWaiter;
        int actualTotal = threadOrders.size();

        System.out.println("Ожидалось заказов: " + expectedTotal);
        System.out.println("Фактически создано: " + actualTotal);

        if (expectedTotal == actualTotal) {
            System.out.println("УСПЕХ: Ни один заказ не потерялся.");
        } else {
            System.out.println("ОШИБКА: Потеряно заказов: " + (expectedTotal - actualTotal));
        }

        System.out.println("\nПримеры созданных заказов (первые 5):");
        threadOrders.stream().limit(5).forEach(System.out::println);
    }
}