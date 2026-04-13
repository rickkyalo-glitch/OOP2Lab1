// SchoolBus extends Bus (grandchild of Vehicle)
public class SchoolBus extends Bus {

    private String schoolName;
    private int studentCapacity;

    public SchoolBus(String brand, String color, int year, int passengerCapacity, String schoolName, int studentCapacity) {
        super(brand, color, year, passengerCapacity);
        this.schoolName = schoolName;
        this.studentCapacity = studentCapacity;
    }

    @Override
    public void accelerate() {
        System.out.println("School Bus accelerates carefully with students on board.");
    }

    @Override
    public void stop() {
        System.out.println("School Bus stops and activates safety lights.");
    }

    @Override
    public void gas() {
        System.out.println("School Bus uses diesel fuel.");
    }

    public void displaySchoolInfo() {
        System.out.println("School: " + schoolName + ", Student Capacity: " + studentCapacity);
    }
}
