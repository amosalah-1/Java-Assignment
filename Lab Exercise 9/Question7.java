public class Question7 {

    static boolean isPalindrome(String s) {
        s = s.replace(" ", "").toLowerCase();

        String reversed = new StringBuilder(s)
                .reverse().toString();

        return s.equals(reversed);
    }

    public static void main(String[] args) {
        String text = "Never odd or even";

        if (isPalindrome(text)) {
            System.out.println(text + " is a palindrome.");
        } else {
            System.out.println(text + " is not a palindrome.");
        }
    }
}
