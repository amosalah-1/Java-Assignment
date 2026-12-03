import java.util.Scanner;

public class MatatuFare {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter distance in km: ");
        double distance = input.nextDouble();

        System.out.print("Are you a student? (Y/N): ");
        char student = input.next().toUpperCase().charAt(0);

        double fare;

        if (distance <= 0) {
            System.out.println("Invalid distance");
        } else {
            if (distance <= 10) {
                fare = 100;
            } else if (distance <= 25) {
                fare = 150;
            } else {
                fare = 250;
            }

            if (student == 'Y') {
                fare = fare - (fare * 0.20);
            }

            System.out.println("Fare: Ksh " + fare);
        }

        input.close();
    }
}
