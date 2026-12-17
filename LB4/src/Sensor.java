public class Sensor {
    private String name;
    private String brand;

    public Sensor(String name, String brand) {
        this.name = name;
        this.brand = brand;
    }

    public String getName() {
        return name;
    }

    public String getBrand() {
        return brand;
    }

    public String read() {
        return "Датчик считывает базовые данные";
    }

    public final void info() {
        System.out.println("Информация: Датчик " + name + " (Бренд: " + brand + ")");
    }
}