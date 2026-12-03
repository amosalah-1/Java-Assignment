public class Question2 {

    static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        int count = 0;

        System.out.println("Prime numbers below 200:");

        for (int n = 2; n < 200; n++) {
            if (isPrime(n)) {
                System.out.print(n + " ");
                count++;
            }
        }

        System.out.println("\nTotal primes: " + count);
    }
}
