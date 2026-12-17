package edu.dvgups.order;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class OrderServiceTest {

    private final Order[] orders =
            {new Retail("R-1", 1000, 3), new Wholesale("W-1", 200, 150), new Preorder(
                    "P-1",
                    5000,
                    2
            )};

    @Test
    void sumByCalculationMatchesDirectTotalSum() {
        OrderService service = new OrderService(orders);
        Calculation calc = Order::total;
        double expected = 3900.0 + 27000.0 + 10500.0;
        assertEquals(expected, service.sumBy(calc), 1e-9);
    }

    @Test
    void selectionRespectsThreshold() {
        OrderService service = new OrderService(orders);
        final double threshold = 5000.0;
        Selection sel = o -> o.total() > threshold;
        List<Order> result = service.select(sel);
        assertEquals(2, result.size());
        assertTrue(result.stream().allMatch(o -> o.total() > threshold));
    }

    @Test
    void emptySelectionWhenThresholdTooHigh() {
        OrderService service = new OrderService(orders);
        final double threshold = 1_000_000.0;
        List<Order> result = service.select(o -> o.total() > threshold);
        assertTrue(result.isEmpty());
    }
}