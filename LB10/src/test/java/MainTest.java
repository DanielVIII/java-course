import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class RoomStatsCalculatorTest {

    private final RoomStatsCalculator calc = new RoomStatsCalculator();

    @Test
    void testFindBest() {
        List<Room> rooms = Arrays.asList(
                new Room("101", "Стандарт", 5000),
                new Room("102", "Люкс", 3000),
                new Room("103", "Апартаменты", 8000)
        );
        Optional<Room> best = calc.findBest(rooms);
        assertTrue(best.isPresent());
        assertEquals("102", best.get().getNum());
        assertEquals(3000, best.get().getPrice());
    }

    @Test
    void testFindBestEmpty() {
        List<Room> empty = List.of();
        assertTrue(calc.findBest(empty).isEmpty());
    }

    @Test
    void testGetCheapRoomNumbers() {
        List<Room> rooms = Arrays.asList(
                new Room("101", "Стандарт", 3500),
                new Room("102", "Стандарт", 6000),
                new Room("103", "Люкс", 4800)
        );
        List<String> cheap = calc.getCheapRoomNumbers(rooms, 5000);
        assertEquals(List.of("101", "103"), cheap);
    }

    @Test
    void testGetAveragePrice() {
        List<Room> rooms = Arrays.asList(
                new Room("101", "Стандарт", 1000),
                new Room("102", "Люкс", 3000)
        );
        assertEquals(2000.0, calc.getAveragePrice(rooms), 0.01);
    }

    @Test
    void testHasExpensiveRoom() {
        List<Room> rooms = List.of(new Room("101", "Люкс", 15000));
        assertTrue(calc.hasExpensiveRoom(rooms, 10000));
        assertFalse(calc.hasExpensiveRoom(rooms, 20000));
    }

    @Test
    void testGroupByType() {
        List<Room> rooms = Arrays.asList(
                new Room("101", "Стандарт", 3500),
                new Room("102", "Люкс", 8000),
                new Room("103", "Стандарт", 4000)
        );
        Map<String, List<Room>> map = calc.groupByType(rooms);
        assertEquals(2, map.size());
        assertEquals(2, map.get("Стандарт").size());
        assertEquals(1, map.get("Люкс").size());
    }

    @Test
    void testNightsBetweenDates() {
        LocalDate in = LocalDate.of(2026, 5, 10);
        LocalDate out = LocalDate.of(2026, 5, 15);
        assertEquals(5, ChronoUnit.DAYS.between(in, out));
    }
}