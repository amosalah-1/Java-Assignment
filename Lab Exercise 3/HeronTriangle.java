public class HeronTriangle {
    public static void main(String[] args) {

        double a = 7;
        double b = 8;
        double c = 9;

        double s = (a + b + c) / 2.0;

        double area = Math.sqrt(
                s * (s - a) * (s - b) * (s - c)
        );

        System.out.printf("Area = %.2f%n", area);
    }
}
