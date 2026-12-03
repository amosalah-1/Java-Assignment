public class Farmer {
    private String name;
    private String memberNumber;
    private double litresDelivered;

    public Farmer(String name, String memberNumber) {
        this.name = name;
        this.memberNumber = memberNumber;
        this.litresDelivered = 0;
    }

    public void deliver(double litres) {
        if (litres <= 0) {
            throw new IllegalArgumentException(
                "Litres must be positive"
            );
        }

        litresDelivered += litres;
    }

    public double payment(double pricePerLitre) {
        double grossPayment =
            litresDelivered * pricePerLitre;

        double levy = grossPayment * 0.02;

        return grossPayment - levy;
    }

    public String toString() {
        return "Name: " + name
            + ", Member Number: " + memberNumber
            + ", Litres Delivered: " + litresDelivered;
    }
}
