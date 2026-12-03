public class SumOfDigits {
    public static void main(String[] args) {

        int number = 2026;

        int digit1 = number / 1000;
        int digit2 = number / 100 % 10;
        int digit3 = number / 10 % 10;
        int digit4 = number % 10;

        int sum = digit1 + digit2 + digit3 + digit4;

        System.out.println("Sum of digits = " + sum);
    }
}
