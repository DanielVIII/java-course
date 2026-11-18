import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testFindBest() {
        List<Main.Room> rooms = Arrays.asList(
                new Main.Room("101", "Стандарт", 5000),
                new Main.Room("102", "Люкс", 3000),
                new Main.Room("103", "Апартаменты", 8000)
        );
        Optional<Main.Room> best = Main.findBest(rooms);
        assertTrue(best.isPresent());
        assertEquals("102", best.get().getNum());
        assertEquals(3000, best.get().getPrice());
    }

    @Test
    void testFindBestEmpty() {
        List<Main.Room> empty = List.of();
        assertTrue(Main.findBest(empty).isEmpty());
    }

    @Test
    void testFilterAndSort() {
        List<Main.Room> rooms = Arrays.asList(
                new Main.Room("103", "Стандарт", 3500),
                new Main.Room("101", "Стандарт", 4000),
                new Main.Room("102", "Люкс", 6000)
        );
        List<String> filtered = rooms.stream()
                                     .filter(r -> r.getPrice() < 5000)
                                     .map(Main.Room::getNum)
                                     .sorted()
                                     .toList();
        assertEquals(List.of("101", "103"), filtered);
    }

    @Test
    void testNightsBetweenDates() {
        LocalDate in = LocalDate.of(2026, 5, 10);
        LocalDate out = LocalDate.of(2026, 5, 15);
        assertEquals(5, ChronoUnit.DAYS.between(in, out));
    }
}