// Bus extends Vehicle
public class Bus extends Vehicle {

    private int passengerCapacity;

    public Bus(String brand, String color, int year, int passengerCapacity) {
        super(brand, color, year);
        this.passengerCapacity = passengerCapacity;
    }

    // Overriding abstract methods from Vehicle
    @Override
    public void accelerate() {
        speed += 10;
        System.out.println("Bus accelerates slowly. Speed: " + speed + " km/h");
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println("Bus stops and opens doors.");
    }

    @Override
    public void gas() {
        System.out.println("Bus uses diesel fuel.");
    }

    public int getPassengerCapacity() {
        return passengerCapacity;
    }
}
