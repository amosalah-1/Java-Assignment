import java.util.Scanner;

public class Question1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter student's full name: ");
        String name = input.nextLine();

        System.out.print("Enter registration number: ");
        String regNo = input.nextLine();

        System.out.print("Enter CAT 1 mark: ");
        double cat1 = input.nextDouble();

        System.out.print("Enter CAT 2 mark: ");
        double cat2 = input.nextDouble();

        System.out.print("Enter CAT 3 mark: ");
        double cat3 = input.nextDouble();

        double mean = (cat1 + cat2 + cat3) / 3;

        System.out.println("\nStudent Name: " + name.toUpperCase());
        System.out.println("Registration Number: " + regNo);
        System.out.printf("Mean Mark: %.2f%n", mean);

        input.close();
    }
}
