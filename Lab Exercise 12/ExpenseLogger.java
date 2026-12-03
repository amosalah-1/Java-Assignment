import java.io.*;
import java.util.Scanner;

public class ExpenseLogger {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try (FileWriter writer =
                 new FileWriter("expenses.csv", true)) {

            while (true) {
                System.out.print("Enter expense description (done to stop): ");
                String description = input.nextLine();

                if (description.equalsIgnoreCase("done")) {
                    break;
                }

                System.out.print("Enter amount: ");
                double amount;

                try {
                    amount = Double.parseDouble(input.nextLine());

                    if (amount < 0) {
                        System.out.println("Amount cannot be negative.");
                        continue;
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Enter a valid amount.");
                    continue;
                }

                writer.write(description + "," + amount
                        + System.lineSeparator());

                System.out.println("Expense saved.");
            }

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
            input.close();
            return;
        }

        double total = 0;

        try (BufferedReader reader =
                 new BufferedReader(new FileReader("expenses.csv"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] fields = line.split(",");

                if (fields.length == 2) {
                    try {
                        total += Double.parseDouble(fields[1]);
                    } catch (NumberFormatException e) {
                        System.out.println("Skipping invalid expense.");
                    }
                }
            }

            System.out.println("Total expenses: " + total);

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }

        input.close();
    }
}
