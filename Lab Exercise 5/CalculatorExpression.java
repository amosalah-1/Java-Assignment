import java.util.Scanner;

public class CalculatorExpression {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double num1 = input.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = input.nextDouble();

        System.out.print("Enter operator (+, -, *, /): ");
        char operator = input.next().charAt(0);

        if (operator == '/' && num2 == 0) {
            System.out.println("Cannot divide by zero");
        } else {
            String result = switch (operator) {
                case '+' -> String.valueOf(num1 + num2);
                case '-' -> String.valueOf(num1 - num2);
                case '*' -> String.valueOf(num1 * num2);
                case '/' -> String.valueOf(num1 / num2);
                default -> "Unknown operator";
            };

            System.out.println("Result: " + result);
        }

        input.close();
    }
}
