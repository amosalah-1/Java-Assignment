import java.util.Scanner;

public class Question2Fix1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = input.nextInt();

        input.nextLine(); // Consume leftover newline

        System.out.print("Enter full name: ");
        String fullName = input.nextLine();

        System.out.println("Age: " + age);
        System.out.println("Full name: " + fullName);

        input.close();
    }
}
