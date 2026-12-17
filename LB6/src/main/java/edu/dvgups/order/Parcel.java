package edu.dvgups.order;

public class Parcel {

    private final String trackNumber;
    private final double weight;

    public Parcel(String trackNumber, double weight) throws OverweightException {
        if (weight <= 0 || weight > 50) {
            throw new OverweightException(
                    "Вес посылки должен быть в диапазоне (0; 50]. Текущий вес: " + weight);
        }
        this.trackNumber = trackNumber;
        this.weight = weight;
    }

    public String getTrackNumber() {
        return trackNumber;
    }

    public double getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return "Посылка[" + trackNumber + ", вес=" + weight + "]";
    }
}