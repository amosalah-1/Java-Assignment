import java.util.Scanner;

public class Question6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double[][] sales = new double[3][4];

        String[] shops = {"Shop 1", "Shop 2", "Shop 3"};

        double[] shopTotals = new double[3];
        double[] monthTotals = new double[4];

        for (int i = 0; i < 3; i++) {
            System.out.println("Enter sales for " + shops[i]);

            for (int j = 0; j < 4; j++) {
                System.out.print("Month " + (j + 1) + ": ");
                sales[i][j] = input.nextDouble();

                shopTotals[i] += sales[i][j];
                monthTotals[j] += sales[i][j];
            }
        }

        int bestShop = 0;

        for (int i = 0; i < 3; i++) {
            System.out.println(shops[i] + " total: "
                    + shopTotals[i]);

            if (shopTotals[i] > shopTotals[bestShop]) {
                bestShop = i;
            }
        }

        for (int j = 0; j < 4; j++) {
            System.out.println("Month " + (j + 1)
                    + " total: " + monthTotals[j]);
        }

        System.out.println("Best shop: " + shops[bestShop]);

        input.close();
    }
}
