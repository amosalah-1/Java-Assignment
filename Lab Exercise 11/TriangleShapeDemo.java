abstract class TriangleDemoShape {
    public abstract double area();
}

class DemoTriangle extends TriangleDemoShape {
    private double a, b, c;

    public DemoTriangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double area() {
        double s = (a + b + c) / 2;

        return Math.sqrt(
            s * (s - a) * (s - b) * (s - c)
        );
    }
}

public class TriangleShapeDemo {
    public static void main(String[] args) {
        DemoTriangle triangle = new DemoTriangle(3, 4, 5);

        System.out.println("Triangle area: "
                + triangle.area());
    }
}
