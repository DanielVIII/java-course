package edu.dvgups.order;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;

public class RoomService {

    public Map<String, List<Room>> groupByType(List<Room> rooms) {
        Map<String, List<Room>> map = new HashMap<>();
        for (Room r : rooms) {
            map.computeIfAbsent(r.getType(), k -> new ArrayList<>()).add(r);
        }
        return map;
    }

    public Set<Integer> getUniqueFloors(List<Room> rooms) {
        Set<Integer> floors = new HashSet<>();
        for (Room r : rooms) {
            floors.add(r.getFloor());
        }
        return floors;
    }

    public List<Room> getTop3Cheapest(List<Room> rooms) {
        List<Room> sortedRooms = new ArrayList<>(rooms);
        sortedRooms.sort(Comparator.comparingDouble(Room::getPrice));
        return sortedRooms.subList(0, Math.min(3, sortedRooms.size()));
    }

    public List<Room> filterRooms(List<Room> rooms, Predicate<Room> predicate) {
        List<Room> result = new ArrayList<>();
        for (Room r : rooms) {
            if (predicate.test(r)) {
                result.add(r);
            }
        }
        return result;
    }

    public <T> double sum(List<T> list, Calculation<T> calc) {
        double total = 0;
        for (T item : list) {
            total += calc.calculate(item);
        }
        return total;
    }
}