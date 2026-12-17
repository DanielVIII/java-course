import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        Path filePath = Path.of("rooms.txt");
        List<Room> rooms;

        try (Stream<String> lines = Files.lines(filePath)) {
            rooms = lines
                    .filter(line -> !line.isBlank())
                    .map(line -> {
                        String[] parts = line.split(";");
                        return new Room(parts[0].trim(), parts[1].trim(), Integer.parseInt(parts[2].trim()));
                    })
                    .collect(Collectors.toList());
            System.out.println("Прочитано из файла: " + rooms.size() + " записей.\n");
        } catch (IOException e) {
            System.err.println("Ошибка чтения файла: " + e.getMessage());
            return;
        }

        RoomStatsCalculator calc = new RoomStatsCalculator();

        System.out.println("Номера дешевле 5000:");
        calc.getCheapRoomNumbers(rooms, 5000).forEach(System.out::println);

        System.out.printf("Средняя цена: %.2f%n", calc.getAveragePrice(rooms));

        System.out.println("Есть номера дороже 10000: " + calc.hasExpensiveRoom(rooms, 10000));
        System.out.println("Все номера дешевле 20000: " + calc.allRoomsCheaperThan(rooms, 20000));

        Map<String, List<Room>> byType = calc.groupByType(rooms);
        System.out.println("\nГруппировка по типу:");
        byType.forEach((type, list) -> {
            System.out.println("  " + type + ":");
            for (Room r : list) {
                System.out.println("    " + r);
            }
        });

        System.out.println("\nOptional (результат поиска):");
        Optional<Room> best = calc.findBest(rooms);

        String bestStr = best.map(r -> "Лучший вариант: " + r.getNum() + " за " + r.getPrice()).orElse("Нет данных");
        System.out.println(bestStr);

        try {
            Room bestObj = calc.findBest(rooms).orElseThrow(() -> new NoSuchElementException("Нет данных для выбора лучшего объекта"));
            System.out.println("Получение объекта: " + bestObj);
        } catch (NoSuchElementException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        List<Room> emptyRooms = List.of();
        String emptyStr = calc.findBest(emptyRooms).map(r -> "Лучший вариант: " + r.getNum()).orElse("Нет данных (пустой список)");
        System.out.println(emptyStr);

        try {
            calc.findBest(emptyRooms).orElseThrow(() -> new NoSuchElementException("Нет данных для выбора лучшего объекта"));
        } catch (NoSuchElementException e) {
            System.out.println("Исключение: " + e.getClass().getSimpleName());
            System.out.println("Текст исключения: " + e.getMessage());
        }

        System.out.println("\njava.time:");
        LocalDate in = LocalDate.of(2026, 5, 10);
        LocalDate out = LocalDate.of(2026, 5, 15);
        long nights = ChronoUnit.DAYS.between(in, out);
        System.out.println("Дата заезда: " + in);
        System.out.println("Дата выезда: " + out);
        System.out.println("Количество ночей: " + nights);
    }
}