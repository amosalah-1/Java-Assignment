import java.util.Scanner;
import java.util.InputMismatchException;

public class IntegerQuotient {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Enter the first integer: ");
            int num1 = input.nextInt();

            System.out.print("Enter the second integer: ");
            int num2 = input.nextInt();

            int quotient = num1 / num2;

            System.out.println("Quotient: " + quotient);

        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter integers only.");

        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");

        } finally {
            System.out.println("Done");
            input.close();
        }
    }
}
