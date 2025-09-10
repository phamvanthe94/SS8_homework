package SS8_ex03;

public class Rectangle implements Colorable {
    private double width;
    private double length;
    private String color;

    public Rectangle(double width, double length, String color) {
        this.width = width;
        this.length = length;
        this.color = color;
    }

    @Override
    public void setColor(String color) {
        this.color = color;
    }

    public void displayColor() {
        System.out.println("Rectangle color: " + color);
    }
}
