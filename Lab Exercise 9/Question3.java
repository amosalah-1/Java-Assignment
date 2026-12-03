import java.util.Scanner;

public class Question3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] days = {
            "Monday", "Tuesday", "Wednesday",
            "Thursday", "Friday", "Saturday", "Sunday"
        };

        double[] rainfall = new double[7];

        double total = 0;
        int dryDays = 0;
        int wettestDay = 0;

        for (int i = 0; i < 7; i++) {
            System.out.print("Rainfall on " + days[i] + " (mm): ");
            rainfall[i] = input.nextDouble();

            total += rainfall[i];

            if (rainfall[i] == 0) {
                dryDays++;
            }

            if (rainfall[i] > rainfall[wettestDay]) {
                wettestDay = i;
            }
        }

        System.out.println("Total rainfall: " + total + " mm");
        System.out.println("Wettest day: " + days[wettestDay]);
        System.out.println("Dry days: " + dryDays);

        input.close();
    }
}
