import java.util.Scanner;

public class Question2 {

    static int indexOfMax(double[] a) {
        int maxIndex = 0;

        for (int i = 1; i < a.length; i++) {
            if (a[i] > a[maxIndex]) {
                maxIndex = i;
            }
        }

        return maxIndex;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] names = new String[5];
        double[] marks = new double[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter student name: ");
            names[i] = input.nextLine();

            System.out.print("Enter marks: ");
            marks[i] = input.nextDouble();
            input.nextLine();
        }

        int index = indexOfMax(marks);

        System.out.println("Top student: " + names[index]);
        System.out.println("Marks: " + marks[index]);

        input.close();
    }
}
