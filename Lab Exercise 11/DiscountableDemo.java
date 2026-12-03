interface Discountable {
    double discount();
}

class StudentTicket implements Discountable {
    private double ticketPrice;

    public StudentTicket(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    @Override
    public double discount() {
        return ticketPrice * 0.20; // 20% discount
    }
}

class BulkOrder implements Discountable {
    private double orderAmount;

    public BulkOrder(double orderAmount) {
        this.orderAmount = orderAmount;
    }

    @Override
    public double discount() {
        return orderAmount * 0.10; // 10% discount
    }
}

public class DiscountableDemo {
    public static void main(String[] args) {
        StudentTicket ticket = new StudentTicket(1000);
        BulkOrder order = new BulkOrder(10000);

        System.out.println("Student ticket discount: KSh "
                + ticket.discount());

        System.out.println("Bulk order discount: KSh "
                + order.discount());
    }
}
