public class RectangleTest {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(5, 4);
        Rectangle r2 = new Rectangle(6, 6);
        Rectangle r3 = new Rectangle(10, 3);

        System.out.println("Rectangle 1");
        System.out.println("Area: " + r1.area());
        System.out.println("Perimeter: " + r1.perimeter());
        System.out.println("Square: " + r1.isSquare());

        System.out.println("\nRectangle 2");
        System.out.println("Area: " + r2.area());
        System.out.println("Perimeter: " + r2.perimeter());
        System.out.println("Square: " + r2.isSquare());

        System.out.println("\nRectangle 3");
        System.out.println("Area: " + r3.area());
        System.out.println("Perimeter: " + r3.perimeter());
        System.out.println("Square: " + r3.isSquare());
    }
}
