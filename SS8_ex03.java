package SS8_ex03;

public class SS8_ex03 {
    public static void main(String[] args) {
        Circle circle = new Circle(2, "Red");
        Rectangle rectangle = new Rectangle(3, 3, "Blue");
        Square square = new Square(3, "Green");
        circle.displayColor();
        rectangle.displayColor();
        square.displayColor();
    }
}
