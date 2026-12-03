public class DiceSimulation {
    public static void main(String[] args) {

        for (int i = 1; i <= 10; i++) {

            int die1 = (int)(Math.random() * 6) + 1;
            int die2 = (int)(Math.random() * 6) + 1;

            int total = die1 + die2;

            System.out.println(
                    "Throw " + i + ": "
                    + die1 + " and " + die2
                    + " = " + total
            );
        }
    }
}
