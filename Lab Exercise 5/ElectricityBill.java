import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter units consumed: ");
        int units = input.nextInt();

        double bill;

        if (units < 0) {
            System.out.println("Invalid units");
        } else if (units <= 30) {
            bill = units * 12;
            System.out.println("Electricity bill: Ksh " + bill);
        } else if (units <= 100) {
            bill = (30 * 12) + ((units - 30) * 20);
            System.out.println("Electricity bill: Ksh " + bill);
        } else {
            bill = (30 * 12) + (70 * 20)
                    + ((units - 100) * 25);

            System.out.println("Electricity bill: Ksh " + bill);
        }

        input.close();
    }
}
