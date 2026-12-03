import java.util.Scanner;

public class Question3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter temperature in Celsius: ");
        double celsius = input.nextDouble();

        double fahrenheit = (celsius * 9 / 5) + 32;
        double kelvin = celsius + 273.15;

        System.out.println("\nTemperature Conversion");
        System.out.println("-------------------------------");
        System.out.printf("%-15s %10s%n", "Celsius", "Value");
        System.out.printf("%-15s %10.1f%n", "Celsius", celsius);
        System.out.printf("%-15s %10.1f%n", "Fahrenheit", fahrenheit);
        System.out.printf("%-15s %10.1f%n", "Kelvin", kelvin);

        input.close();
    }
}
