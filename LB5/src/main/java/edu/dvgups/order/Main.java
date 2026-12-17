package edu.dvgups.order;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Order[] orders = {
                new Retail("R-1", 1000L, 3),
                new Retail("R-2", 500L, 1),
                new Wholesale("W-1", 200L, 150),
                new Wholesale("W-2", 300L, 10),
                new Preorder("P-1", 5000L, 2),
                new Preorder("P-2", 1200L, 4)
        };
        OrderService service = new OrderService(orders);

        Calculation anon = new Calculation() {
            @Override
            public long calculate(Order order) {
                return order.total();
            }
        };
        long sumAnon = service.sumBy(anon);

        Calculation lambda = o -> ё ;
        long sumLambda = service.sumBy(lambda);

        System.out.printf("Сумма через анонимный класс: %d%n", sumAnon);
        System.out.printf("Сумма через лямбду        : %d%n", sumLambda);
        System.out.println("Совпадение: " + (sumAnon == sumLambda));

        final long threshold1 = 5000L;
        Selection above1 = o -> o.total() > threshold1;
        System.out.println("Заказы с суммой > " + threshold1 + ": " + service.select(above1));

        final long threshold2 = 1000000L;
        Selection above2 = o -> o.total() > threshold2;
        List<Order> empty = service.select(above2);
        System.out.println("Заказы с суммой > " + threshold2 + ": " + empty);
        System.out.println("Пустой результат отбора: " + empty.isEmpty());

        Runnable report = service::printReport;
        report.run();

        service.printPolymorphicReport();
    }
}