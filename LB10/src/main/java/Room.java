public class Room {
    String num;
    String type;
    int price;

    public Room(String num, String type, int price) {
        this.num = num;
        this.type = type;
        this.price = price;
    }

    public String getNum() { return num; }
    public String getType() { return type; }
    public int getPrice() { return price; }

    @Override
    public String toString() {
        return "Номер " + num + " (тип: " + type + ", цена: " + price + ")";
    }
}