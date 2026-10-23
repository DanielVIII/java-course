package edu.dvgups.order;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        Order[] orders = {new Retail("R-1", 1000, 3), new Retail("R-2", 500, 1), new Wholesale(
                "W-1",
                200,
                150
        ), new Wholesale("W-2", 300, 10), new Preorder("P-1", 5000, 2), new Preorder(
                "P-2",
                1200,
                4
        )};
        OrderService service = new OrderService(orders);

        Calculation anon = new Calculation() {
            @Override
            public double calculate(Order order) {
                return order.total();
            }
        };
        double sumAnon = service.sumBy(anon);

        Calculation lambda = o -> o.total();
        double sumLambda = service.sumBy(lambda);

        System.out.printf("Сумма через анонимный класс: %.2f%n", sumAnon);
        System.out.printf("Сумма через лямбду        : %.2f%n", sumLambda);
        System.out.println("Совпадение: " + (Math.abs(sumAnon - sumLambda) < 1e-9));

        final double threshold1 = 5000.0;
        Selection above1 = o -> o.total() > threshold1;
        System.out.println("Заказы с суммой > " + threshold1 + ": " + service.select(above1));

        final double threshold2 = 1_000_000.0;
        Selection above2 = o -> o.total() > threshold2;
        List<Order> empty = service.select(above2);
        System.out.println("Заказы с суммой > " + threshold2 + ": " + empty);
        System.out.println("Пустой результат отбора: " + empty.isEmpty());

        Runnable report = service::printReport;
        report.run();

        service.printPolymorphicReport();
    }
}