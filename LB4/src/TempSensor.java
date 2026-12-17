public class TempSensor extends Sensor {
    private String unit;

    public TempSensor(String name, String brand, String unit) {
        super(name, brand);
        this.unit = unit;
    }

    public String getUnit() {
        return unit;
    }

    @Override
    public String read() {
        return "Измерение температуры окружающей среды в единицах: " + unit;
    }
}