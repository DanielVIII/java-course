import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class RoomStatsCalculator {

    public Optional<Room> findBest(List<Room> rooms) {
        return rooms.stream().min(Comparator.comparingInt(Room::getPrice));
    }

    public List<String> getCheapRoomNumbers(List<Room> rooms, int maxPrice) {
        return rooms.stream()
                    .filter(r -> r.getPrice() < maxPrice)
                    .map(Room::getNum)
                    .sorted()
                    .collect(Collectors.toList());
    }

    public double getAveragePrice(List<Room> rooms) {
        return rooms.stream().mapToInt(Room::getPrice).average().orElse(0);
    }

    public boolean hasExpensiveRoom(List<Room> rooms, int threshold) {
        return rooms.stream().anyMatch(r -> r.getPrice() > threshold);
    }

    public boolean allRoomsCheaperThan(List<Room> rooms, int threshold) {
        return rooms.stream().allMatch(r -> r.getPrice() < threshold);
    }

    public Map<String, List<Room>> groupByType(List<Room> rooms) {
        return rooms.stream().collect(Collectors.groupingBy(Room::getType));
    }
}