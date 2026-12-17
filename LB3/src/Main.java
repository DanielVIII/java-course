import java.util.Objects;

enum ParcelStatus {
    ACCEPTED,
    IN_TRANSIT,
    SORTING,
    DELIVERED
}

class Parcel {
    private String trackingId;
    private double weight;
    private String city;
    private ParcelStatus status;

    public Parcel(String trackingId, double weight, String city) {
        if (trackingId == null || trackingId.trim().isEmpty()) {
            System.out.println("Ошибка: Номер отслеживания не может быть пустым.");
            return;
        }
        if (weight <= 0) {
            System.out.println("Ошибка: Вес посылки должен быть больше 0.");
            return;
        }
        if (city == null || city.trim().isEmpty()) {
            System.out.println("Ошибка: Город не может быть пустым.");
            return;
        }

        this.trackingId = trackingId;
        this.weight = weight;
        this.city = city;
        this.status = ParcelStatus.ACCEPTED;
    }

    public String getTrackingId() {
        return trackingId;
    }

    public double getWeight() {
        return weight;
    }

    public String getCity() {
        return city;
    }

    public ParcelStatus getStatus() {
        return status;
    }

    public void setStatus(ParcelStatus status) {
        if (status == null) {
            System.out.println("Ошибка: Статус не может быть пустым.");
            return;
        }
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Parcel parcel = (Parcel) o;
        return Objects.equals(trackingId, parcel.trackingId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(trackingId);
    }

    @Override
    public String toString() {
        return "Посылка [ID: " + trackingId + ", Вес: " + weight + " кг, Город: " + city + ", Статус: " + status + "]";
    }
}

class ParcelStorage {
    private Parcel[] storage;
    private int count;

    public ParcelStorage(int capacity) {
        this.storage = new Parcel[capacity];
        this.count = 0;
    }

    public void add(Parcel parcel) {
        if (parcel == null || parcel.getTrackingId() == null) {
            return;
        }
        if (count >= storage.length) {
            System.out.println("Ошибка: Хранилище заполнено.");
            return;
        }
        storage[count] = parcel;
        count++;
    }

    public void printAll() {
        for (int i = 0; i < count; i++) {
            System.out.println(storage[i]);
        }
    }

    public void findByCity(String targetCity) {
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (storage[i].getCity().equalsIgnoreCase(targetCity)) {
                System.out.println(storage[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Посылки для города " + targetCity + " не найдены.");
        }
    }

    public void remove(String trackingId) {
        int indexToRemove = -1;
        for (int i = 0; i < count; i++) {
            if (storage[i].getTrackingId().equals(trackingId)) {
                indexToRemove = i;
                break;
            }
        }

        if (indexToRemove == -1) {
            System.out.println("Посылка с ID " + trackingId + " не найдена для удаления.");
            return;
        }

        for (int i = indexToRemove; i < count - 1; i++) {
            storage[i] = storage[i + 1];
        }
        storage[count - 1] = null;
        count--;
        System.out.println("Посылка " + trackingId + " успешно удалена.");
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Лабораторная работа №3");
        System.out.println("Студент: Левочкин Д.Е. | Группа: БОМ31ТВР | Вариант: 10\n");

        ParcelStorage storage = new ParcelStorage(10);

        Parcel p1 = new Parcel("RU123", 2.5, "Москва");
        Parcel p2 = new Parcel("RU456", 0.8, "Хабаровск");
        Parcel p3 = new Parcel("RU789", 12.0, "Москва");
        Parcel p4 = new Parcel("RU012", 4.3, "Владивосток");

        p1.setStatus(ParcelStatus.IN_TRANSIT);
        p2.setStatus(ParcelStatus.DELIVERED);
        p3.setStatus(ParcelStatus.SORTING);
        p4.setStatus(ParcelStatus.IN_TRANSIT);

        storage.add(p1);
        storage.add(p2);
        storage.add(p3);
        storage.add(p4);

        System.out.println("Список всех посылок в хранилище:");
        storage.printAll();
        System.out.println();

        System.out.println("Поиск посылок по городу Москва:");
        storage.findByCity("Москва");
        System.out.println();

        System.out.println("Удаление посылки RU456:");
        storage.remove("RU456");
        System.out.println();

        System.out.println("Список посылок после удаления:");
        storage.printAll();
    }
}