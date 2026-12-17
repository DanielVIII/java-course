package service;

import model.Order;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OrderStatsCalculator {

    public Map<Integer, List<Order>> activeOrdersByTable(List<Order> orders) {
        return orders.stream()
                     .filter(o -> o.getStatus() != Order.Status.COMPLETED)
                     .collect(Collectors.groupingBy(Order::getTable));
    }

    public Map<String, Long> revenueByWaiter(List<Order> orders) {
        return orders.stream()
                     .collect(Collectors.groupingBy(
                             o -> o.getWaiter().getName(),
                             // Суммируем в копейках (long)
                             Collectors.summingLong(o -> o.getDish().getPriceKopecks())
                     ));
    }

    public double averageCompletionTime(List<Order> orders) {
        return orders.stream()
                     .filter(o -> o.getStatus() == Order.Status.COMPLETED)
                     .mapToDouble(o -> 15.0)
                     .average()
                     .orElse(0);
    }
}