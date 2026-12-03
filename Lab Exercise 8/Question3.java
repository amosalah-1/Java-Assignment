public class Question3 {

    static int max(int a, int b) {
        return (a > b) ? a : b;
    }

    static int max(int a, int b, int c) {
        return max(max(a, b), c);
    }

    static double max(double a, double b) {
        return (a > b) ? a : b;
    }

    public static void main(String[] args) {
        System.out.println(max(10, 20));
        System.out.println(max(10, 20, 30));
        System.out.println(max(15.5, 12.8));
    }
}
