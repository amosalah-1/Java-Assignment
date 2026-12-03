import java.util.Scanner;

public class Question5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[1000];

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = i + 1;
        }

        System.out.print("Enter number to search (1-1000): ");
        int target = input.nextInt();

        int low = 0;
        int high = numbers.length - 1;
        int comparisons = 0;
        int position = -1;

        while (low <= high) {
            int mid = (low + high) / 2;
            comparisons++;

            if (numbers[mid] == target) {
                position = mid;
                break;
            } else if (numbers[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        if (position != -1) {
            System.out.println("Number found at index: " + position);
        } else {
            System.out.println("Number not found.");
        }

        System.out.println("Comparisons: " + comparisons);

        input.close();
    }
}
