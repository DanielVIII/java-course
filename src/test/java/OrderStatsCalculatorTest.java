import model.Order;

import org.junit.jupiter.api.Test;

import service.OrderStatsCalculator;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OrderStatsCalculatorTest {

    private final OrderStatsCalculator calc = new OrderStatsCalculator();

    @Test
    void testActiveOrdersByTable() {
        List<Order> orders = List.of(
                new Order(1, "Паста", "Иван", LocalDateTime.now(), "новый"),
                new Order(1, "Салат", "Иван", LocalDateTime.now(), "выполнен"),
                new Order(2, "Стейк", "Петр", LocalDateTime.now(), "готовится")
        );
        Map<Integer, List<Order>> result = calc.activeOrdersByTable(orders);
        assertEquals(2, result.size());
        assertEquals(1, result.get(1).size()); // На столе 1 только один активный (новый)
        assertEquals(1, result.get(2).size());
    }

    @Test
    void testRevenueByWaiter() {
        List<Order> orders = List.of(
                new Order(1, "Паста", "Иван", LocalDateTime.now(), "выполнен"), // 500
                new Order(2, "Стейк", "Петр", LocalDateTime.now(), "выполнен"), // 1500
                new Order(3, "Салат", "Иван", LocalDateTime.now(), "выполнен")  // 300
        );
        Map<String, Double> rev = calc.revenueByWaiter(orders);
        assertEquals(800.0, rev.get("Иван"), 0.01);
        assertEquals(1500.0, rev.get("Петр"), 0.01);
    }

    @Test
    void testAverageCompletionTime() {
        List<Order> orders = List.of(
                new Order(1, "Паста", "Иван", LocalDateTime.now(), "выполнен"),
                new Order(2, "Стейк", "Петр", LocalDateTime.now(), "новый")
        );
        assertTrue(calc.averageCompletionTime(orders) > 0);
    }
}