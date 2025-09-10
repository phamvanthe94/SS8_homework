package SS8_ex03;

public class Circle implements Colorable {
    private double radius;
    private String color;

    public Circle(double radius, String color) {
        this.radius = radius;
        this.color = color;
    }

    @Override
    public void setColor(String color) {
        this.color = color;
    }

    public void displayColor() {
        System.out.println("Circle color: " + color);
    }

}
