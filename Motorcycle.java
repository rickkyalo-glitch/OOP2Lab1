// Motorcycle extends Vehicle (inherits from Vehicle)
public class Motorcycle extends Vehicle {

    private boolean hasSidecar;

    public Motorcycle(String brand, String color, int year, boolean hasSidecar) {
        super(brand, color, year); // Call Vehicle constructor
        this.hasSidecar = hasSidecar;
    }

    // Overriding abstract methods from Vehicle
    @Override
    public void accelerate() {
        speed += 20;
        System.out.println("Motorcycle accelerates! Speed: " + speed + " km/h");
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println("Motorcycle stops.");
    }

    @Override
    public void gas() {
        System.out.println("Motorcycle uses petrol fuel.");
    }
}
