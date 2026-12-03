public class Convert {
    public static void main(String[] args) {

        // Update this rate using the Central Bank of Kenya
        // exchange rate before use.
        final double EXCHANGE_RATE = 129.20;

        double kenyaShillings = 50000;
        double dollars = kenyaShillings / EXCHANGE_RATE;

        System.out.printf("KSh %.2f = USD %.2f%n",
                kenyaShillings, dollars);
    }
}

