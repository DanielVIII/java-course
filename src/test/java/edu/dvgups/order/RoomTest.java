package edu.dvgups.order;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.Test;

class RoomServiceTest {
    private final RoomService service = new RoomService();

    private final List<Room> testRooms = List.of(
            new Room("101", "Стандарт", 3000, 1),
            new Room("102", "Стандарт", 4000, 1),
            new Room("201", "Люкс", 8000, 2),
            new Room("202", "Люкс", 9000, 2),
            new Room("301", "Апартаменты", 12000, 3)
    );

    @Test
    void testGroupByType() {
        Map<String, List<Room>> result = service.groupByType(testRooms);
        assertEquals(3, result.size());
        assertEquals(2, result.get("Стандарт").size());
        assertEquals(2, result.get("Люкс").size());
        assertEquals(1, result.get("Апартаменты").size());
    }

    @Test
    void testGetUniqueFloors() {
        Set<Integer> floors = service.getUniqueFloors(testRooms);
        assertEquals(3, floors.size());
        assertTrue(floors.contains(1));
        assertTrue(floors.contains(2));
        assertTrue(floors.contains(3));
    }

    @Test
    void testGetTop3Cheapest() {
        List<Room> top3 = service.getTop3Cheapest(testRooms);
        assertEquals(3, top3.size());
        assertEquals(3000, top3.get(0).getPrice());
        assertTrue(top3.get(0).getPrice() <= top3.get(1).getPrice());
        assertTrue(top3.get(1).getPrice() <= top3.get(2).getPrice());
    }

    @Test
    void testFilterRooms() {
        List<Room> expensive = service.filterRooms(testRooms, r -> r.getPrice() > 6000);
        assertEquals(3, expensive.size());
    }

    @Test
    void testSum() {
        double total = service.sum(testRooms, Room::getPrice);
        assertEquals(36000.0, total, 0.01);

        double emptySum = service.sum(List.of(), Room::getPrice);
        assertEquals(0.0, emptySum, 0.01);
    }
}