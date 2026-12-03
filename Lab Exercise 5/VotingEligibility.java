import java.util.Scanner;

public class VotingEligibility {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = input.nextInt();

        if (age >= 18) {
            System.out.println("Eligible to vote");
        } else {
            int yearsRemaining = 18 - age;
            System.out.println("Years remaining: " + yearsRemaining);
        }

        input.close();
    }
}
