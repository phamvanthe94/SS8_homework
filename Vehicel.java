package SS8_ex02;

public class Vehicel {
    // attribute
    protected String name;
    protected int speed;

    // Constructor
    public Vehicel(String name, int speed) {
        this.name = name;
        this.speed = speed;
    }

    //method
    public void displayInfo() {
    }

    public void start() {
        System.out.println("Vehicle is starting...");
    }
}
