// SportsCar also extends Vehicle AND implements Automobile
public class SportsCar extends Vehicle implements Automobile {

    private int turboBoost;
    private String fuelType;

    public SportsCar(String brand, String color, int year, int turboBoost, String fuelType) {
        super(brand, color, year);
        this.turboBoost = turboBoost;
        this.fuelType = fuelType;
    }

    // Overriding Vehicle abstract methods
    @Override
    public void accelerate() {
        speed += 50;
        System.out.println("Sports car zooms! Speed: " + speed + " km/h");
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println("Sports car brakes hard and stops.");
    }

    @Override
    public void gas() {
        System.out.println("Sports car uses premium " + fuelType + " fuel.");
    }

    // Implementing Automobile interface methods
    @Override
    public void openTrunk() {
        System.out.println("Sports car boot (small trunk) is open.");
    }

    @Override
    public void turnOnAC() {
        System.out.println("Sports car AC blasting cold air.");
    }

    @Override
    public void playRadio() {
        System.out.println("Sports car booming sound system ON.");
    }

    @Override
    public String getFuelType() {
        return fuelType;
    }
}
