import model.Order;
import service.FileParser;
import service.OrderStatsCalculator;

import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

public class Main {

    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        FileParser parser = new FileParser();
        OrderStatsCalculator calc = new OrderStatsCalculator();

        LOGGER.info("Запуск обработки заказов...");
        List<Order> orders = parser.parseOrders("data/orders.txt");
        LOGGER.info("Успешно загружено заказов: " + orders.size());

        System.out.println("\nАктивные заказы по столикам");
        Map<Integer, List<Order>> active = calc.activeOrdersByTable(orders);
        active.forEach((table, list) -> System.out.println("Стол " + table + ": " + list));

        System.out.println("\nВыручка по официантам");
        Map<String, Double> revenue = calc.revenueByWaiter(orders);
        revenue.forEach((waiter, sum) -> System.out.printf("%s: %.2f руб.%n", waiter, sum));

        System.out.printf(
                "%nСреднее время выполнения%n%.2f мин.%n",
                calc.averageCompletionTime(orders)
        );
    }
}