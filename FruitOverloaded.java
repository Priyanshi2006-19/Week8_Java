class FRUIT {
    String color;
    String taste;
    int price;

    FRUIT() {
        color = "Unknown";
        taste = "Unknown";
        price = 0;
    }

    FRUIT(String c) {
        color = c;
        taste = "Unknown";
        price = 0;
    }

    FRUIT(String c, String t) {
        color = c;
        taste = t;
        price = 0;
    }

    FRUIT(String c, String t, int p) {
        color = c;
        taste = t;
        price = p;
    }

    void display() {
        System.out.println(color + " " + taste + " " + price);
    }

    public static void main(String[] args) {
        FRUIT f1 = new FRUIT();
        FRUIT f2 = new FRUIT("Red");
        FRUIT f3 = new FRUIT("Green", "Sour");
        FRUIT f4 = new FRUIT("Yellow", "Sweet", 120);

        f1.display();
        f2.display();
        f3.display();
        f4.display();
    }
}
