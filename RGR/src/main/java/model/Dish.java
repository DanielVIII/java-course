package model;

public class Dish {
    private final String name;
    private final long priceKopecks; // храним в копейках!

    public Dish(String name, long priceKopecks) {
        this.name = name;
        this.priceKopecks = priceKopecks;
    }

    public String getName() { return name; }
    public long getPriceKopecks() { return priceKopecks; }

    @Override
    public String toString() {
        // Красивый вывод: рубли.копейки
        return String.format("%s (%d.%02d руб.)", name, priceKopecks / 100, priceKopecks % 100);
    }
}