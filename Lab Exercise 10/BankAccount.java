public class BankAccount {
private String[] transactions = new String[5];
private int transactionCount = 0;
private double balance;

public boolean isOverdrawnRisk(double amount) {
    return amount > balance;
}

public void statement() {
    System.out.println("Last Transactions:");

    int start = Math.max(0, transactionCount - 5);

    for (int i = start; i < transactionCount; i++) {
        int index = i % 5;
        System.out.println(transactions[index]);
    }
}
}
