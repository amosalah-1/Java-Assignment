import java.util.Scanner;

public class Question8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = input.nextLine();

        String[] words = sentence.trim().split("\\s+");

        String longestWord = "";

        for (String word : words) {
            System.out.println(word + " - Length: " + word.length());

            if (word.length() > longestWord.length()) {
                longestWord = word;
            }
        }

        System.out.println("Longest word: " + longestWord);

        input.close();
    }
}
