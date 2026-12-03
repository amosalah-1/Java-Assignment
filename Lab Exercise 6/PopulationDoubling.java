public class PopulationDoubling {
    public static void main(String[] args) {

        double population = 50000;
        double target = 100000;

        int years = 0;

        while (population < target) {

            population = population * 1.023;

            years++;
        }

        System.out.println("Years to double = " + years);
        System.out.println("Final population = " + population);
    }
}
