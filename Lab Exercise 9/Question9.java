import java.util.Scanner;

public class Question9 {

    static String initials(String fullName) {
        String[] names = fullName.trim().split("\\s+");

        String result = "";

        for (String name : names) {
            result += Character.toUpperCase(name.charAt(0)) + ".";
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter full name: ");
        String fullName = input.nextLine();

        System.out.println("Initials: " + initials(fullName));

        input.close();
    }
}
