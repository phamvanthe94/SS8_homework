package SS8_ex01;

public class Dog extends Animals{
    // attribute
    private String breed;


    // Contructor
    public Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }

    // method
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Giống chó : " + breed);
    }

    @Override
    public void makeSound() {
        System.out.println("Âm thanh : Woof Woof");
    }
}
