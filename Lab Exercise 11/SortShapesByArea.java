import java.util.Arrays;

abstract class Shape implements Comparable<Shape> {
    public abstract double area();

    @Override
    public int compareTo(Shape other) {
        return Double.compare(this.area(), other.area());
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public String toString() {
        return "Circle: " + area();
    }
}

class Rectangle extends Shape {
    private double length, width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double area() {
        return length * width;
    }

    @Override
    public String toString() {
        return "Rectangle: " + area();
    }
}

class Triangle extends Shape {
    private double a, b, c;

    public Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double area() {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s-a) * (s-b) * (s-c));
    }

    @Override
    public String toString() {
        return "Triangle: " + area();
    }
}

public class SortShapesByArea {
    public static void main(String[] args) {
        Shape[] plots = {
            new Circle(3),
            new Rectangle(4, 5),
            new Triangle(3, 4, 5),
            new Rectangle(2, 3)
        };

        Arrays.sort(plots);

        System.out.println("Shapes sorted by area:");

        for (Shape shape : plots) {
            System.out.println(shape);
        }
    }
}
