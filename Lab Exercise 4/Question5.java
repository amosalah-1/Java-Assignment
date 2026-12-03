import java.util.Scanner;

public class Question5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = input.nextLine();

        int length = sentence.length();
        char first = sentence.charAt(0);
        char last = sentence.charAt(length - 1);
        int spacePosition = sentence.indexOf(' ');

        System.out.println("Length: " + length);
        System.out.println("First character: " + first);
        System.out.println("Last character: " + last);
        System.out.println("First space position: " + spacePosition);
        System.out.println("Lowercase: " + sentence.toLowerCase());

        input.close();
    }
}
