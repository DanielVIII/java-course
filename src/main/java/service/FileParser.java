package service;

import model.Order;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class FileParser {

    private static final Logger LOGGER = Logger.getLogger(FileParser.class.getName());

    public List<Order> parseOrders(String fileName) {
        List<Order> orders = new ArrayList<>();
        try {
            List<String> lines = Files.readAllLines(Paths.get(fileName));
            for (String line : lines) {
                try {
                    String[] parts = line.split(";");
                    if (parts.length < 5) {
                        throw new IllegalArgumentException("Недостаточно данных");
                    }
                    int table = Integer.parseInt(parts[0].trim());
                    String dish = parts[1].trim();
                    String waiter = parts[2].trim();
                    LocalDateTime timestamp = LocalDateTime.parse(parts[3].trim());
                    String status = parts[4].trim();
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
}