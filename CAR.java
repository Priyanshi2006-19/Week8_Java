public class CAR {
    // Data members
    private String model;
    private String color;
    private double price;

    // Default constructor
    public CAR() {
        this("Unknown", "White", 0.0); // constructor chaining
    }

    // One-argument constructor
    public CAR(String model) {
        this(model, "White", 0.0); // constructor chaining
    }

    // Two-argument constructor
    public CAR(String model, String color) {
        this(model, color, 0.0); // constructor chaining
    }

    // Main constructor with all fields (used for chaining)
    private CAR(String model, String color, double price) {
        this.model = model;
        this.color = color;
        this.price = price;
    }

    // Setters
    public void setModel(String model) {
        this.model = model;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Getters
    public String getModel() {
        return model;
    }

    public String getColor() {
        return color;
    }

    public double getPrice() {
        return price;
    }

    // Method to set details using setters
    public void setDetails(String model, String color, double price) {
        setModel(model);
        setColor(color);
        setPrice(price);
    }

    // Method to get details using getters
    public String getDetails() {
        return "Model: " + getModel() + ", Color: " + getColor() + ", Price: " + getPrice();
    }

    // Display method
    public void display() {
        System.out.println(getDetails());
    }

    // Main method to test
    public static void main(String[] args) {
        // Object 1 - Default constructor
        CAR car1 = new CAR();
        car1.setDetails("Honda City", "Black", 1200000);
        car1.display();

        // Object 2 - One-argument constructor
        CAR car2 = new CAR("Maruti Swift");
        car2.setDetails("Maruti Swift", "Red", 800000);
        car2.display();

        // Object 3 - Two-argument constructor
        CAR car3 = new CAR("Hyundai Creta", "Blue");
        car3.setDetails("Hyundai Creta", "Blue", 1500000);
        car3.display();
    }
}