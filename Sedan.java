public class Sedan extends Vehicle implements Automobile {

    private String fuelType;
    private boolean acOn;

    public Sedan(String brand, String color, int year, String fuelType) {
        super(brand, color, year);
        this.fuelType = fuelType;
        this.acOn = false;
    }

    @Override
    public void accelerate() {
        speed += 15;
        System.out.println("Sedan accelerates smoothly. Speed: " + speed + " km/h");
    }

    public void accelerate(int amount) {
        speed += amount;
        System.out.println("Sedan accelerates by " + amount + " km/h. Speed: " + speed + " km/h");
    }

    public void accelerate(int amount, String mode) {
        speed += amount;
        System.out.println("Sedan accelerates in " + mode + " mode by " + amount + " km/h. Speed: " + speed + " km/h");
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println("Sedan brakes and stops.");
    }

    @Override
    public void gas() {
        System.out.println("Sedan uses " + fuelType + " fuel.");
    }

    @Override
    public void openTrunk() {
        System.out.println("Sedan trunk is now open.");
    }

    @Override
    public void turnOnAC() {
        acOn = true;
        System.out.println("Sedan AC is now ON.");
    }

    @Override
    public void playRadio() {
        System.out.println("Sedan radio is playing.");
    }

    @Override
    public String getFuelType() {
        return fuelType;
    }
}
