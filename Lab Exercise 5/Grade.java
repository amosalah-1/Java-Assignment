import java.util.Scanner;

public class Grade {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter grade (A, B, C, D): ");
        char grade = input.next().toUpperCase().charAt(0);

        String remark = switch (grade) {
            case 'A' -> "Excellent";
            case 'B' -> "Good";
            case 'C' -> "Average";
            case 'D' -> "Pass";
            default -> "Fail";
        };

        System.out.println("Remark: " + remark);

        input.close();
    }
}
