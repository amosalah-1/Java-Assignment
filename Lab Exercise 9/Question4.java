import java.util.Arrays;

public class Question4 {
    public static void main(String[] args) {
        int[] numbers = {64, 25, 12, 22, 11};

        System.out.println("Original array: " + Arrays.toString(numbers));

        for (int i = 0; i < numbers.length - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[j] < numbers[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = numbers[i];
            numbers[i] = numbers[minIndex];
            numbers[minIndex] = temp;

            System.out.println("Pass " + (i + 1) + ": "
                    + Arrays.toString(numbers));
        }
    }
}
