import java.util.Scanner;

public class Question6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter email address: ");
        String email = input.nextLine();

        int atPosition = email.indexOf('@');

        String username = email.substring(0, atPosition);
        String domain = email.substring(atPosition + 1);

        System.out.println("Username: " + username);
        System.out.println("Domain: " + domain);

        input.close();
    }
}
