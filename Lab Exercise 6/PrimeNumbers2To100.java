public class PrimeNumbers2To100 {
    public static void main(String[] args) {

        int count = 0;

        for (int number = 2; number <= 100; number++) {

            boolean prime = true;

            for (int i = 2; i < number; i++) {

                if (number % i == 0) {
                    prime = false;
                    break;
                }
            }

            if (prime) {
                System.out.print(number + " ");
                count++;
            }
        }

        System.out.println();
        System.out.println("Total prime numbers = " + count);
    }
}
