package edu.dvgups.order;

import java.util.ArrayList;
import java.util.List;

public class OrderService {
    private final Order[] orders;

    public OrderService(Order[] orders) {
        this.orders = orders.clone();
    }

    public long sumBy(Calculation calc) { // long
        long sum = 0L;
        for (Order o : orders) {
            sum += calc.calculate(o);
        }
        return sum;
    }

    public List<Order> select(Selection selection) {
        List<Order> result = new ArrayList<>();
        for (Order o : orders) {
            if (selection.test(o)) {
                result.add(o);
            }
        }
        return result;
    }

    public void printReport() {
        System.out.println("=== ОТЧЕТ ПО ЗАКАЗАМ ===");
        for (Order o : orders) {
            System.out.println(o);
            if (o instanceof Payable p) {
                System.out.printf("   К оплате: %d, Оплачено: %b%n", p.amountToPay(), p.isPaid());
            }
            if (o instanceof Shippable s) {
                System.out.printf("   Доставка: %d, Дней: %d%n", s.shippingCost(), s.deliveryDays());
            }
        }
        System.out.println("========================");
    }

    public void printPolymorphicReport() {
        for (Order o : orders) {
            long payable = (o instanceof Payable p) ? p.amountToPay() : 0L;
            long ship = (o instanceof Shippable s) ? s.shippingCost() : 0L;
            System.out.printf("%s: Итого=%d, К оплате=%d, Доставка=%d%n", o.getId(), o.total(), payable, ship);
        }
    }
}