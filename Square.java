package SS8_ex03;

public class Square implements Colorable {
    private double side;
    private String color;

    public Square(double side, String color) {
        this.side = side;
        this.color = color;
    }

    @Override
    public void setColor(String color) {
        this.color = color;
    }

    public void displayColor() {
        System.out.println("Square color: " + color);
    }
}
