import java.util.Scanner;

public class Question1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[10];
        int sumEven = 0;

        System.out.println("Enter 10 integers:");

        for (int i = 0; i < 10; i++) {
            numbers[i] = input.nextInt();

            if (numbers[i] % 2 == 0) {
                sumEven += numbers[i];
            }
        }

        System.out.println("Numbers in reverse order:");

        for (int i = 9; i >= 0; i--) {
            System.out.print(numbers[i] + " ");
        }

        System.out.println("\nSum of even numbers: " + sumEven);

        input.close();
    }
}
