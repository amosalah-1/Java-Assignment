public class Question4 {

    static long powerLoop(int base, int exp) {
        long result = 1;

        for (int i = 1; i <= exp; i++) {
            result *= base;
        }

        return result;
    }

    static long powerRecursive(int base, int exp) {
        if (exp == 0) {
            return 1;
        }

        return base * powerRecursive(base, exp - 1);
    }

    public static void main(String[] args) {
        int base = 2;
        int exp = 5;

        System.out.println("Using loop: "
                + powerLoop(base, exp));

        System.out.println("Using recursion: "
                + powerRecursive(base, exp));
    }
}
