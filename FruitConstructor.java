import java.util.Scanner;

class FRUIT {
    String color;
    String taste;
    int price;

    FRUIT(String c, String t, int p) {
        color = c;
        taste = t;
        price = p;
    }

    void display() {
        System.out.println(color + " " + taste + " " + price);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String c = sc.next();
        String t = sc.next();
        int p = sc.nextInt();
        FRUIT f = new FRUIT(c, t, p);
        f.display();
    }
}
