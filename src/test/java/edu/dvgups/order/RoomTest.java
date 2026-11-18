package edu.dvgups.order;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class RoomTest {

    @Test
    void testRoomFields() {
        Room room = new Room("101", "Standard", 3000.0, 1);
        assertEquals("101", room.getNum());
        assertEquals("Standard", room.getType());
        assertEquals(3000.0, room.getPrice());
        assertEquals(1, room.getFloor());
    }

    @Test
    void testCalculationSum() {
        List<Room> rooms = new ArrayList<>();
        rooms.add(new Room("1", "Lux", 5000.0, 2));
        rooms.add(new Room("2", "Lux", 6000.0, 2));

        Calculation<Room> calc = Room::getPrice;
        double sum = Main.sum(rooms, calc);

        assertEquals(11000.0, sum);
    }

    @Test
    void testEmptySum() {
        List<Room> empty = new ArrayList<>();
        Calculation<Room> calc = Room::getPrice;
        assertEquals(0.0, Main.sum(empty, calc));
    }
}