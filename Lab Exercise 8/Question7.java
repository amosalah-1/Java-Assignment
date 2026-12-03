public class Question7 {

    static double simpleInterest(
            double p, double rate, int years) {

        return (p * rate * years) / 100;
    }

    static double simpleInterest(
            double p, double rate) {

        return simpleInterest(p, rate, 1);
    }

    public static void main(String[] args) {
        System.out.println(
                simpleInterest(10000, 5, 3));

        System.out.println(
                simpleInterest(10000, 5));
    }
}
