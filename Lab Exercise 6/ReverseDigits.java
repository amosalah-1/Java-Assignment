import java.util.Scanner;

public class ReverseDigits {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        int original = number;
        int reverse = 0;
        int count = 0;

        while (number > 0) {

            int digit = number % 10;

            reverse = reverse * 10 + digit;

            number = number / 10;

            count++;
        }

        if (original == 0) {
            count = 1;
        }

        System.out.println("Reverse = " + reverse);
        System.out.println("Number of digits = " + count);

        input.close();
    }
}
