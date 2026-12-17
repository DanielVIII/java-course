package edu.dvgups.order;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) throws IOException {
        List<String> lines = Files.readAllLines(Path.of("src/main/resources/rooms.txt"));
        List<Room> rooms = new ArrayList<>();

        for (String line : lines) {
            try {
                String[] parts = line.split(";");
                if (parts.length != 4) {
                    throw new IllegalArgumentException("Неверный формат");
                }
                rooms.add(new Room(parts[0], parts[1], Double.parseDouble(parts[2]), Integer.parseInt(parts[3])));
            } catch (Exception e) {
                System.out.println("Ошибка в строке: " + line);
            }
        }

        RoomService service = new RoomService();

        System.out.println("--- Группировка по типам ---");
        Map<String, List<Room>> map = service.groupByType(rooms);
        map.forEach((k, v) -> System.out.println(k + ": " + v));

        Set<Integer> floors = service.getUniqueFloors(rooms);
        System.out.println("\nВсего комнат: " + rooms.size());
        System.out.println("Уникальные этажи (" + floors.size() + "): " + floors);

        System.out.println("\n--- Топ-3 дешевых ---");
        List<Room> top3 = service.getTop3Cheapest(rooms);
        top3.forEach(System.out::println);

        Predicate<Room> predicate = r -> r.getPrice() > 6000;
        System.out.println("\n--- Дороже 6000 ---");
        List<Room> expensive = service.filterRooms(rooms, predicate);
        expensive.forEach(System.out::println);

        Function<Room, String> function = r -> "Отчет: " + r.getNum() + " | Цена: " + r.getPrice();
        Consumer<String> consumer = System.out::println;
        System.out.println("\n--- Отчет ---");
        for (Room r : rooms) {
            consumer.accept(function.apply(r));
        }

        Calculation<Room> calc = Room::getPrice;
        double sumAll = service.sum(rooms, calc);
        System.out.println("\nСумма всех цен: " + sumAll);

        double sumExpensive = service.sum(expensive, calc);
        System.out.println("Сумма дорогих (>6000): " + sumExpensive);
    }
}