package transaction;

public class Account {
    private final String number;
    private double balance;
    private final StringBuilder history = new StringBuilder();

    public Account(String number, double openingBalance) {
        if (!Double.isFinite(openingBalance) || openingBalance < 0)
            throw new IllegalArgumentException("Invalid opening balance.");
        this.number = number;
        balance = openingBalance;
        record("Opening", openingBalance);
    }
    private void validate(double amount) {
        if (!Double.isFinite(amount) || amount <= 0)
            throw new IllegalArgumentException("Amount must be positive.");
    }
    private void record(String action, double amount) {
        history.append(String.format("%s: Rs. %.2f | Balance: Rs. %.2f%n",
                action, amount, balance));
    }
    public void deposit(double amount) {
        validate(amount);
        balance += amount;
        record("Deposit", amount);
    }
    public void withdraw(double amount) {
        validate(amount);
        if (amount > balance)
            throw new IllegalArgumentException("Insufficient balance.");
        balance -= amount;
        record("Withdrawal", amount);
    }
    public String getNumber() { return number; }
    public double getBalance() { return balance; }
    public String getHistory() { return history.toString(); }
}
