public class Main {
    public static void main(String[] args) {

        System.out.println("=== Creating a Sedan ===");
        Sedan myCar = new Sedan("Toyota", "Silver", 2022, "Petrol");
        myCar.displayInfo();

        System.out.println("\n--- Method OVERRIDING (Sedan overrides Vehicle's accelerate) ---");
        myCar.accelerate(); // calls Sedan's version, not a generic one

        System.out.println("\n--- Method OVERLOADING (same name, different parameters) ---");
        myCar.accelerate(30);               // overloaded version 1
        myCar.accelerate(50, "Sport");      // overloaded version 2

        System.out.println("\n--- Other Sedan methods ---");
        myCar.stop();
        myCar.gas();
        myCar.openTrunk();
        myCar.turnOnAC();
        myCar.playRadio();

        System.out.println("\n=== Polymorphism Demo ===");
        // Vehicle reference pointing to different subclass objects
        Vehicle v1 = new Motorcycle("Yamaha", "Black", 2021, false);
        Vehicle v2 = new Bus("KBS", "Blue", 2019, 60);
        Vehicle v3 = new Sedan("Honda", "White", 2023, "Diesel");

        v1.accelerate(); // calls Motorcycle's accelerate
        v2.accelerate(); // calls Bus's accelerate
        v3.accelerate(); // calls Sedan's accelerate
    }
}
