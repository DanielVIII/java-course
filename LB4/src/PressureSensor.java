public class PressureSensor extends Sensor {
    private int minRange;
    private int maxRange;

    public PressureSensor(String name, String brand, int minRange, int maxRange) {
        super(name, brand);
        this.minRange = minRange;
        this.maxRange = maxRange;
    }

    public int getMinRange() {
        return minRange;
    }

    public int getMaxRange() {
        return maxRange;
    }

    @Override
    public String read() {
        return "Измерение давления в системе. Диапазон: от " + minRange + " до " + maxRange + " кПа";
    }
}