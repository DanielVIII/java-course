package edu.dvgups.order;

public class Room {
    private String num;
    private String type;
    private double price;
    private int floor;

    public Room(String num, String type, double price, int floor) {
        this.num = num;
        this.type = type;
        this.price = price;
        this.floor = floor;
    }

    public String getNum() { return num; }
    public String getType() { return type; }
    public double getPrice() { return price; }
    public int getFloor() { return floor; }

    @Override
    public String toString() {
        return "Комната " + num + " (" + type + ", " + price + " руб., этаж " + floor + ")";
    }
}