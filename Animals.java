package SS8_ex01;

public class Animals {
    // attribute
    protected String name;
    protected int age;

    // parameterized constructor
    public Animals(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // method
    public void makeSound() {
        System.out.println("Some generic sound");
    }

    public void displayInfo() {
        System.out.printf("Tên :%s, Tuổi: %s\n", this.name, this.age);
    }

}
