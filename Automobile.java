// Interface - defines a contract that classes must follow
public interface Automobile {

    // Constants (interfaces can have constants)
    int MAX_PASSENGERS = 5;
    int MAX_SPEED = 200;

    // Abstract methods (all methods in an interface are abstract by default)
    void openTrunk();
    void turnOnAC();
    void playRadio();
    String getFuelType();
}
