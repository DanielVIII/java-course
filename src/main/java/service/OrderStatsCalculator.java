package service;

import model.Order;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OrderStatsCalculator {

    public Map<Integer, List<Order>> activeOrdersByTable(List<Order> orders) {
        return orders.stream()
                     .filter(o -> !"выполнен".equalsIgnoreCase(o.getStatus()))
                     .collect(Collectors.groupingBy(Order::getTable));
    }

    public Map<String, Double> revenueByWaiter(List<Order> orders) {
        return orders.stream()
                     .collect(Collectors.groupingBy(
                             Order::getWaiter,
                             Collectors.summingDouble(this::dishPrice)
                     ));
    }

    public double averageCompletionTime(List<Order> orders) {
        return orders.stream()
                     .filter(o -> "выполнен".equalsIgnoreCase(o.getStatus()))
                     .mapToDouble(o -> 15.0) // Заглушка, так как в Order нет времени завершения
                     .average()
                     .orElse(0);
    }

    private double dishPrice(Order order) {
        return switch (order.getDish().toLowerCase()) {
            case "паста" -> 500.0;
            case "стейк" -> 1500.0;
            case "салат" -> 300.0;
            case "суп" -> 250.0;
            default -> 200.0;
        };
    }
}