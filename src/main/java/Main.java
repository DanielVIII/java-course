import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

public class Main {

    public static class Room {

        String num;
        String type;
        int price;

        public Room(String num, String type, int price) {
            this.num = num;
            this.type = type;
            this.price = price;
        }

        public String getNum() {
            return num;
        }

        public String getType() {
            return type;
        }

        public int getPrice() {
            return price;
        }

        @Override
        public String toString() {
            return "Номер " + num + " (тип: " + type + ", цена: " + price + ")";
        }
    }

    public static Optional<Room> findBest(List<Room> rooms) {
        return rooms.stream().min(Comparator.comparingInt(Room::getPrice));
    }

    public static void main(String[] args) {
        List<Room> rooms = Arrays.asList(
                new Room("101", "Стандарт", 3500),
                new Room("102", "Стандарт", 4000),
                new Room("201", "Люкс", 8000),
                new Room("202", "Люкс", 9500),
                new Room("103", "Стандарт", 4800),
                new Room("203", "Апартаменты", 12000),
                new Room("204", "Апартаменты", 15000),
                new Room("301", "Люкс", 7000),
                new Room("104", "Стандарт", 4999),
                new Room("302", "Люкс", 8500)
        );

        System.out.println("--- Номера дешевле 5000 (Filter + Map + Sort) ---");
        rooms.stream()
             .filter(r -> r.getPrice() < 5000)
             .map(Room::getNum)
             .sorted()
             .forEach(System.out::println);

        double avg = rooms.stream().mapToInt(Room::getPrice).average().orElse(0);
        System.out.printf("Средняя цена (Average): %.2f%n", avg);

        boolean hasExpensive = rooms.stream().anyMatch(r -> r.getPrice() > 10000);
        boolean allCheap = rooms.stream().allMatch(r -> r.getPrice() < 20000);
        System.out.println("Есть номера дороже 10000 (anyMatch): " + hasExpensive);
        System.out.println("Все номера дешевле 20000 (allMatch): " + allCheap);

        Map<String, List<Room>> byType =
                rooms.stream().collect(Collectors.groupingBy(Room::getType));
        System.out.println("\n--- Группировка по типу (groupingBy) ---");
        byType.forEach((type, list) -> System.out.println(type + ": " + list));

        System.out.println("\n--- Optional (результат поиска) ---");
        Optional<Room> best = findBest(rooms);

        String bestStr =
                best.map(r -> "Лучший вариант (map+orElse): " + r.getNum() + " за " + r.getPrice())
                    .orElse("Нет данных");
        System.out.println(bestStr);

        try {
            Room bestObj = findBest(rooms).orElseThrow(() -> new NoSuchElementException(
                    "Нет данных для выбора лучшего объекта"));
            System.out.println("Получение объекта (orElseThrow): " + bestObj);
        } catch (NoSuchElementException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        List<Room> emptyRooms = List.of();
        String emptyStr = findBest(emptyRooms).map(r -> "Лучший вариант: " + r.getNum())
                                              .orElse("Нет данных (orElse на пустом списке)");
        System.out.println(emptyStr);

        try {
            findBest(emptyRooms).orElseThrow(() -> new NoSuchElementException(
                    "Нет данных для выбора лучшего объекта"));
        } catch (NoSuchElementException e) {
            System.out.println("Исключение (orElseThrow на пустом списке): " + e.getClass()
                                                                                .getSimpleName());
            System.out.println("Текст исключения: " + e.getMessage());
        }

        System.out.println("\n--- java.time ---");
        LocalDate in = LocalDate.of(2026, 5, 10);
        LocalDate out = LocalDate.of(2026, 5, 15);
        long nights = ChronoUnit.DAYS.between(in, out);
        System.out.println("Дата заезда (check-in): " + in);
        System.out.println("Дата выезда (check-out): " + out);
        System.out.println("Количество ночей: " + nights);
    }
}