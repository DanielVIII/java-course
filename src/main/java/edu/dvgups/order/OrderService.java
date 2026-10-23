package edu.dvgups.order;

import java.util.ArrayList;
import java.util.List;

public class OrderService {

    private final Order[] orders;

    public OrderService(Order[] orders) {
        this.orders = orders.clone();
    }

    public double sumBy(Calculation calc) {
        double sum = 0.0;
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
                System.out.printf("   К оплате: %.2f, Оплачено: %b%n", p.amountToPay(), p.isPaid());
            }
            if (o instanceof Shippable s) {
                System.out.printf(
                        "   Доставка: %.2f, Дней: %d%n",
                        s.shippingCost(),
                        s.deliveryDays()
                );
            }
        }
        System.out.println("========================");
    }

    public void printPolymorphicReport() {
        for (Order o : orders) {
            double payable = (o instanceof Payable p) ? p.amountToPay() : 0.0;
            double ship = (o instanceof Shippable s) ? s.shippingCost() : 0.0;
            System.out.printf(
                    "%s: Итого=%.2f, К оплате=%.2f, Доставка=%.2f%n",
                    o.getId(),
                    o.total(),
                    payable,
                    ship
            );
        }
    }
}