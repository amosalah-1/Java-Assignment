import java.util.Scanner;

public class PositiveIntegerStats {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int number;
        int count = 0;
        int sum = 0;
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;

        System.out.println("Enter positive integers (-1 to stop):");

        while (true) {
            number = input.nextInt();

            if (number == -1) {
                break;
            }

            if (number > 0) {
                count++;
                sum += number;

                if (number > largest) {
                    largest = number;
                }

                if (number < smallest) {
                    smallest = number;
                }
            }
        }

        System.out.println("Count = " + count);
        System.out.println("Sum = " + sum);

        if (count > 0) {
            System.out.println("Largest = " + largest);
            System.out.println("Smallest = " + smallest);
        } else {
            System.out.println("No positive integers entered.");
        }

        input.close();
    }
}
