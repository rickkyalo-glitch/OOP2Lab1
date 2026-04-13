// Abstract class - cannot be instantiated directly
public abstract class Vehicle {

    // Data (fields)
    protected String brand;
    protected String color;
    protected int year;
    protected double speed;

    // Constructor
    public Vehicle(String brand, String color, int year) {
        this.brand = brand;
        this.color = color;
        this.year = year;
        this.speed = 0;
    }

    // Abstract methods - subclasses MUST implement these
    public abstract void accelerate();
    public abstract void stop();
    public abstract void gas();

    // Regular method available to all subclasses
    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Color: " + color + ", Year: " + year);
    }
}
