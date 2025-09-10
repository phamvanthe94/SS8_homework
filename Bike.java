package SS8_ex02;

public class Bike extends Vehicel {
    public Bike(String name, int speed) {
        super(name, speed);
    }

    @Override
    public void displayInfo() {
        System.out.printf("Bike Name: %s, Speed: %d km/h\n", name, speed);
    }
}
