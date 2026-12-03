public class FarmerTest {
    public static void main(String[] args) {
        Farmer f1 = new Farmer("Peter", "F001");
        Farmer f2 = new Farmer("Mary", "F002");
        Farmer f3 = new Farmer("John", "F003");

        f1.deliver(100);
        f2.deliver(150);
        f3.deliver(200);

        double price = 50;

        System.out.println(f1);
        System.out.println("Payment: "
            + f1.payment(price));

        System.out.println();

        System.out.println(f2);
        System.out.println("Payment: "
            + f2.payment(price));

        System.out.println();

        System.out.println(f3);
        System.out.println("Payment: "
            + f3.payment(price));
    }
}
