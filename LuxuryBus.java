// LuxuryBus extends Bus (grandchild of Vehicle)
public class LuxuryBus extends Bus {

    private boolean hasWifi;
    private boolean hasToilet;

    public LuxuryBus(String brand, String color, int year, int passengerCapacity, boolean hasWifi, boolean hasToilet) {
        super(brand, color, year, passengerCapacity);
        this.hasWifi = hasWifi;
        this.hasToilet = hasToilet;
    }

    @Override
    public void accelerate() {
        System.out.println("Luxury Bus accelerates smoothly and quietly.");
    }

    @Override
    public void stop() {
        System.out.println("Luxury Bus stops gently for passenger comfort.");
    }

    @Override
    public void gas() {
        System.out.println("Luxury Bus uses diesel fuel.");
    }

    public void showAmenities() {
        System.out.println("WiFi: " + (hasWifi ? "Yes" : "No") + ", Toilet: " + (hasToilet ? "Yes" : "No"));
    }
}
