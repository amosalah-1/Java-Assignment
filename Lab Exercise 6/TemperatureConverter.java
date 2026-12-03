import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\nTemperature Converter");
            System.out.println("1. Celsius to Fahrenheit");
            System.out.println("2. Fahrenheit to Celsius");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Celsius: ");
                    double celsius = input.nextDouble();

                    double fahrenheit =
                            (celsius * 9 / 5) + 32;

                    System.out.println(
                            "Fahrenheit = " + fahrenheit);
                    break;

                case 2:
                    System.out.print("Enter Fahrenheit: ");
                    double f = input.nextDouble();

                    double c = (f - 32) * 5 / 9;

                    System.out.println("Celsius = " + c);
                    break;

                case 3:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 3);

        input.close();
    }
}
