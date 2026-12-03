public class Area {
    public static void main(String[] args) {

        double length = 100.0;
        double width = 50.0;

        double area = length * width;
        double acres = area / 4046.86;

        System.out.println("Length: " + length + " metres");
        System.out.println("Width: " + width + " metres");

        System.out.println("Area: " + area + " square metres");
        System.out.println("Area: " + acres + " acres");
    }
}
