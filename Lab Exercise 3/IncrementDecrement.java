public class IncrementDecrement {
    public static void main(String[] args) {

        int x = 5;
        int y = x++ * 2;
        System.out.println("x = " + x + ", y = " + y);

        x = 5;
        y = ++x * 2;
        System.out.println("x = " + x + ", y = " + y);

        x = 5;
        y = x-- + --x;
        System.out.println("x = " + x + ", y = " + y);
    }
}
