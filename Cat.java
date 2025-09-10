package SS8_ex01;

public class Cat extends Animals {
    // attribute
    private String fulColor;

    // Constructor
    public Cat(String name, int age, String fulColor) {
        super(name, age);
        this.fulColor = fulColor;
    }

    // method
    @Override
    public void makeSound() {
        System.out.println("Âm thanh : Meow Meow");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Màu lông: " + fulColor);
    }
}
