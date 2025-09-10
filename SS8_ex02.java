package SS8_ex02;

public class SS8_ex02 {
    public static void main(String[] args) {
        Vehicel car = new Car("Toyota", 120);
        Vehicel bike = new Bike("Yamaha", 80);
        car.start();
        car.displayInfo();
        bike.start();
        bike.displayInfo();
    }
}

