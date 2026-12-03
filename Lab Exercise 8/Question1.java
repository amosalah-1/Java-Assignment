public class Question1 {

    static double celsiusToFahrenheit(double c) {
        return (c * 9 / 5) + 32;
    }

    public static void main(String[] args) {
        System.out.println("Celsius\tFahrenheit");

        for (int c = 0; c <= 100; c += 10) {
            System.out.println(c + "\t"
                    + celsiusToFahrenheit(c));
        }
    }
}
