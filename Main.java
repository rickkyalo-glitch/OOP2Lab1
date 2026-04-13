public class Main {
    public static void main(String[] args) {

        System.out.println("=== Creating a Sedan ===");
        Sedan myCar = new Sedan("Toyota", "Silver", 2022, "Petrol");
        myCar.displayInfo();

        System.out.println("\n--- Method Overriding ---");
        myCar.accelerate();

        System.out.println("\n--- Method Overloading ---");
        myCar.accelerate(30);
        myCar.accelerate(50, "Sport");

        System.out.println("\n--- Other Sedan methods ---");
        myCar.stop();
        myCar.gas();
        myCar.openTrunk();
        myCar.turnOnAC();
        myCar.playRadio();

        System.out.println("\n=== Polymorphism Demo ===");
        Vehicle v1 = new Motorcycle("Yamaha", "Black", 2021, false);
        Vehicle v2 = new Bus("KBS", "Blue", 2019, 60);
        Vehicle v3 = new Sedan("Honda", "White", 2023, "Diesel");

        v1.accelerate();
        v2.accelerate();
        v3.accelerate();
    }
}
