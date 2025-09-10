package SS8_ex02;

public class Car extends Vehicel{
    public Car(String name, int speed) {
        super(name, speed);
    }

    @Override
    public void displayInfo() {
        System.out.printf("Name: %s, Speed: %d km/h\n",name, speed);
    }
}
