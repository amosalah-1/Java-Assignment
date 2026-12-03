import java.util.Scanner;

public class ReadDouble {

    public static double readDouble(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);

            String input = in.nextLine();

            try {
                return Double.parseDouble(input);

            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double number = readDouble(input, "Enter a decimal: ");

        System.out.println("You entered: " + number);

        input.close();
    }
}
