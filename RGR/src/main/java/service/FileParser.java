package service;

import model.Dish;
import model.Order;
import model.Waiter;
import util.AppLogger;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class FileParser {
    private static final Logger LOGGER = AppLogger.getLogger(FileParser.class);

    public List<Order> parseOrders(String fileName) {
        List<Order> orders = new ArrayList<>();
        try {
            List<String> lines = Files.readAllLines(Paths.get(fileName));
            for (String line : lines) {
                try {
                    String[] parts = line.split(";");
                    if (parts.length < 5) throw new IllegalArgumentException("Недостаточно данных");

                    int table = Integer.parseInt(parts[0].trim());
                    String dishName = parts[1].trim();
                    Dish dish = new Dish(dishName, getPriceKopecks(dishName));
                    Waiter waiter = new Waiter(parts[2].trim(), parts[2].hashCode());
                    LocalDateTime timestamp = LocalDateTime.parse(parts[3].trim());
                    Order.Status status = Order.Status.valueOf(parts[4].trim().toUpperCase());

                    orders.add(new Order(table, dish, waiter, timestamp, status));
                } catch (Exception e) {
                    LOGGER.warning("Пропущена битая строка: " + line + " | Причина: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            LOGGER.severe("Ошибка чтения файла: " + e.getMessage());
        }
        return orders;
    }

    private long getPriceKopecks(String dishName) {
        return switch (dishName.toLowerCase()) {
            case "паста" -> 50000L;
            case "стейк" -> 150000L;
            case "салат" -> 30000L;
            case "суп" -> 25000L;
            default -> 20000L;
        };
    }
}