public class HumiditySensor extends Sensor {
    private double precision;

    public HumiditySensor(String name, String brand, double precision) {
        super(name, brand);
        this.precision = precision;
    }

    public double getPrecision() {
        return precision;
    }

    @Override
    public String read() {
        return "Измерение относительной влажности воздуха. Погрешность: " + precision + "%";
    }
}