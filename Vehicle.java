public abstract class Vehicle {

    protected String brand;
    protected String color;
    protected int year;
    protected double speed;

    public Vehicle(String brand, String color, int year) {
        this.brand = brand;
        this.color = color;
        this.year = year;
        this.speed = 0;
    }

    public abstract void accelerate();
    public abstract void stop();
    public abstract void gas();

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Color: " + color + ", Year: " + year);
    }
}
