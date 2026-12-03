import java.util.Scanner;
import java.util.Locale;

public class Question4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter loan principal: ");
        double principal = input.nextDouble();

        System.out.print("Enter annual interest rate (%): ");
        double rate = input.nextDouble();

        System.out.print("Enter loan period in years: ");
        int years = input.nextInt();

        double interest = (principal * rate * years) / 100;
        double total = principal + interest;

        System.out.printf(Locale.US,
                "Simple Interest: Ksh %,.2f%n", interest);

        System.out.printf(Locale.US,
                "Total Repayable: Ksh %,.2f%n", total);

        input.close();
    }
}
