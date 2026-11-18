package edu.dvgups.order;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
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

        // Группировка по типу
        Map<String, List<Room>> map = new HashMap<>();
        for (Room r : rooms) {
            map.computeIfAbsent(r.getType(), k -> new ArrayList<>()).add(r);
        }
        System.out.println("--- Группировка по типам ---");
        map.forEach((k, v) -> System.out.println(k + ": " + v));

        // Множество этажей
        Set<Integer> floors = new HashSet<>();
        for (Room r : rooms) {
            floors.add(r.getFloor());
        }
        System.out.println("\nВсего комнат: " + rooms.size());
        System.out.println("Уникальные этажи (" + floors.size() + "): " + floors);

        // Сортировка топ-3 по возрастанию цены
        rooms.sort(Comparator.comparingDouble(Room::getPrice));
        System.out.println("\n--- Топ-3 дешевых ---");
        for (int i = 0; i < Math.min(3, rooms.size()); i++) {
            System.out.println(rooms.get(i));
        }

        // Функциональные интерфейсы
        Predicate<Room> predicate = r -> r.getPrice() > 6000;
        System.out.println("\n--- Дороже 6000 ---");
        for (Room r : rooms) {
            if (predicate.test(r)) System.out.println(r);
        }

        Function<Room, String> function = r -> "Отчет: " + r.getNum() + " | Цена: " + r.getPrice();
        Consumer<String> consumer = System.out::println;
        System.out.println("\n--- Отчет ---");
        for (Room r : rooms) {
            consumer.accept(function.apply(r));
        }

        Calculation<Room> calc = Room::getPrice;
        double sumAll = sum(rooms, calc);
        System.out.println("\nСумма всех цен: " + sumAll);

        List<Room> expensive = new ArrayList<>();
        for (Room r : rooms) {
            if (predicate.test(r)) expensive.add(r);
        }
        System.out.println("Сумма дорогих (>6000): " + sum(expensive, calc));
    }

    public static <T> double sum(List<T> list, Calculation<T> calc) {
        double total = 0;
        for (T item : list) {
            total += calc.calculate(item);
        }
        return total;
    }
}